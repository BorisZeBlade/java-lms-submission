package com.example.lms.repository;

import com.example.lms.model.Submission;

import java.util.List;
import java.util.Optional;

public interface SubmissionRepository {

    Submission create(Submission submission);

    Optional<Submission> findById(String id);

    List<Submission> findAll();

    Submission update(String id, Submission submission);

    boolean delete(String id);
}
