package com.example.lms.service;

import com.example.lms.model.Submission;
import com.example.lms.repository.SubmissionRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class SubmissionService {

    private final SubmissionRepository repository;

    public SubmissionService(SubmissionRepository repository) {
        this.repository = repository;
    }

    public Submission createSubmission(String studentName,
                                       String assignmentTitle,
                                       String fileUrl) {

        Submission s = new Submission();
        s.setStudentName(studentName);
        s.setAssignmentTitle(assignmentTitle);
        s.setFileUrl(fileUrl);
        s.setSubmittedAt(LocalDateTime.now());
        s.setGrade(null);

        return repository.create(s);
    }

    public List<Submission> getAllSubmissions() {
        return repository.findAll();
    }

    public Optional<Submission> getSubmissionById(String id) {
        return repository.findById(id);
    }

    public Submission updateGrade(String id, Double grade) {
        Submission s = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Submission not found"));

        s.setGrade(grade);
        return repository.update(id, s);
    }

    public boolean deleteSubmission(String id) {
        return repository.delete(id);
    }
}
