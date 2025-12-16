package com.example.lms.repository.mongo;

import com.example.lms.model.Submission;
import com.example.lms.repository.SubmissionRepository;
import com.mongodb.client.*;
import com.mongodb.client.model.Filters;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

public class MongoSubmissionRepository implements SubmissionRepository {

    private final MongoCollection<Document> collection;

    public MongoSubmissionRepository(String uri, String dbName, String collectionName) {
        MongoClient client = MongoClients.create(uri);
        MongoDatabase database = client.getDatabase(dbName);
        this.collection = database.getCollection(collectionName);
    }

    @Override
    public Submission create(Submission s) {
        Document doc = new Document()
                .append("studentName", s.getStudentName())
                .append("assignmentTitle", s.getAssignmentTitle())
                .append("fileUrl", s.getFileUrl())
                .append("submittedAt", Date.from(
                        s.getSubmittedAt().atZone(ZoneId.systemDefault()).toInstant()))
                .append("grade", s.getGrade());

        collection.insertOne(doc);
        return s;
    }

    @Override
    public Optional<Submission> findById(String id) {
        Document doc = collection.find(Filters.eq("_id", new ObjectId(id))).first();
        if (doc == null) return Optional.empty();
        return Optional.of(fromDocument(doc));
    }

    @Override
    public List<Submission> findAll() {
        List<Submission> list = new ArrayList<>();
        for (Document doc : collection.find()) {
            list.add(fromDocument(doc));
        }
        return list;
    }

    @Override
    public Submission update(String id, Submission s) {
        Document doc = new Document()
                .append("studentName", s.getStudentName())
                .append("assignmentTitle", s.getAssignmentTitle())
                .append("fileUrl", s.getFileUrl())
                .append("submittedAt", Date.from(
                        s.getSubmittedAt().atZone(ZoneId.systemDefault()).toInstant()))
                .append("grade", s.getGrade());

        collection.replaceOne(Filters.eq("_id", new ObjectId(id)), doc);
        return s;
    }

    @Override
    public boolean delete(String id) {
        return collection.deleteOne(Filters.eq("_id", new ObjectId(id)))
                .getDeletedCount() > 0;
    }

    private Submission fromDocument(Document doc) {
        Submission s = new Submission();
        s.setStudentName(doc.getString("studentName"));
        s.setAssignmentTitle(doc.getString("assignmentTitle"));
        s.setFileUrl(doc.getString("fileUrl"));

        Date date = doc.getDate("submittedAt");
        if (date != null) {
            s.setSubmittedAt(LocalDateTime.ofInstant(
                    date.toInstant(), ZoneId.systemDefault()));
        }

        Object gradeObj = doc.get("grade");
        if (gradeObj instanceof Number) {
            s.setGrade(((Number) gradeObj).doubleValue());
        }

        return s;
    }
}
