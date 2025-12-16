package com.example.lms.model;

import java.time.LocalDateTime;

public class Submission {

    private Long id;
    private String studentName;
    private String assignmentTitle;
    private String fileUrl;
    private LocalDateTime submittedAt;
    private Double grade;

    public Submission() {
    }

    public Submission(Long id,
                      String studentName,
                      String assignmentTitle,
                      String fileUrl,
                      LocalDateTime submittedAt,
                      Double grade) {
        this.id = id;
        this.studentName = studentName;
        this.assignmentTitle = assignmentTitle;
        this.fileUrl = fileUrl;
        this.submittedAt = submittedAt;
        this.grade = grade;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getAssignmentTitle() {
        return assignmentTitle;
    }

    public void setAssignmentTitle(String assignmentTitle) {
        this.assignmentTitle = assignmentTitle;
    }

    public String getFileUrl() {
        return fileUrl;
    }

    public void setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl;
    }

    public LocalDateTime getSubmittedAt() {
        return submittedAt;
    }

    public void setSubmittedAt(LocalDateTime submittedAt) {
        this.submittedAt = submittedAt;
    }

    public Double getGrade() {
        return grade;
    }

    public void setGrade(Double grade) {
        this.grade = grade;
    }

    @Override
    public String toString() {
        return "Submission{" +
                "id=" + id +
                ", studentName='" + studentName + '\'' +
                ", assignmentTitle='" + assignmentTitle + '\'' +
                ", fileUrl='" + fileUrl + '\'' +
                ", submittedAt=" + submittedAt +
                ", grade=" + grade +
                '}';
    }
}
