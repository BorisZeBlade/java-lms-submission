package com.example.lms;

import com.example.lms.config.AppConfig;
import com.example.lms.repository.SubmissionRepository;
import com.example.lms.repository.mongo.MongoSubmissionRepository;
import com.example.lms.repository.postgres.PostgresSubmissionRepository;
import com.example.lms.service.SubmissionService;

public class Main {

    public static void main(String[] args) {

        SubmissionRepository repository;

        if (AppConfig.REPO_TYPE.equalsIgnoreCase("MONGO")) {
            System.out.println("Using MongoDB repository");
            repository = new MongoSubmissionRepository(
                    AppConfig.MONGO_URI,
                    AppConfig.MONGO_DB,
                    AppConfig.MONGO_COLLECTION
            );
        } else {
            System.out.println("Using PostgreSQL repository");
            repository = new PostgresSubmissionRepository(
                    AppConfig.PG_URL,
                    AppConfig.PG_USER,
                    AppConfig.PG_PASSWORD
            );
        }

        SubmissionService service = new SubmissionService(repository);

        var created = service.createSubmission(
                "Timur",
                "Submission in LMS",
                "https://example.com/file.pdf"
        );

        System.out.println("Created:");
        System.out.println(created);

        System.out.println("\nAll submissions:");
        service.getAllSubmissions().forEach(System.out::println);
    }
}
