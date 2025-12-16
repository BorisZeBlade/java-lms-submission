package com.example.lms.repository.postgres;

import com.example.lms.model.Submission;
import com.example.lms.repository.SubmissionRepository;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PostgresSubmissionRepository implements SubmissionRepository {

    private final String url;
    private final String user;
    private final String password;

    public PostgresSubmissionRepository(String url, String user, String password) {
        this.url = url;
        this.user = user;
        this.password = password;
    }

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }

    @Override
    public Submission create(Submission s) {
        String sql = """
            INSERT INTO submissions (student_name, assignment_title, file_url, submitted_at, grade)
            VALUES (?, ?, ?, ?, ?)
            RETURNING id
        """;

        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, s.getStudentName());
            ps.setString(2, s.getAssignmentTitle());
            ps.setString(3, s.getFileUrl());
            ps.setTimestamp(4, Timestamp.valueOf(s.getSubmittedAt()));
            if (s.getGrade() == null) {
                ps.setNull(5, Types.NUMERIC);
            } else {
                ps.setDouble(5, s.getGrade());
            }

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                s.setId(rs.getLong("id"));
            }
            return s;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Optional<Submission> findById(String id) {
        String sql = "SELECT * FROM submissions WHERE id = ?";

        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setLong(1, Long.parseLong(id));
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return Optional.of(map(rs));
            }
            return Optional.empty();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Submission> findAll() {
        String sql = "SELECT * FROM submissions ORDER BY id DESC";
        List<Submission> list = new ArrayList<>();

        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(map(rs));
            }
            return list;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Submission update(String id, Submission s) {
        String sql = """
            UPDATE submissions
            SET student_name = ?, assignment_title = ?, file_url = ?, submitted_at = ?, grade = ?
            WHERE id = ?
        """;

        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, s.getStudentName());
            ps.setString(2, s.getAssignmentTitle());
            ps.setString(3, s.getFileUrl());
            ps.setTimestamp(4, Timestamp.valueOf(
                    s.getSubmittedAt() == null ? LocalDateTime.now() : s.getSubmittedAt()
            ));
            if (s.getGrade() == null) {
                ps.setNull(5, Types.NUMERIC);
            } else {
                ps.setDouble(5, s.getGrade());
            }
            ps.setLong(6, Long.parseLong(id));

            ps.executeUpdate();
            s.setId(Long.parseLong(id));
            return s;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean delete(String id) {
        String sql = "DELETE FROM submissions WHERE id = ?";

        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setLong(1, Long.parseLong(id));
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private Submission map(ResultSet rs) throws SQLException {
        Submission s = new Submission();
        s.setId(rs.getLong("id"));
        s.setStudentName(rs.getString("student_name"));
        s.setAssignmentTitle(rs.getString("assignment_title"));
        s.setFileUrl(rs.getString("file_url"));
        Timestamp ts = rs.getTimestamp("submitted_at");
        if (ts != null) {
            s.setSubmittedAt(ts.toLocalDateTime());
        }
        Object gradeObj = rs.getObject("grade");
        if (gradeObj != null) {
            s.setGrade(((Number) gradeObj).doubleValue());
        }
        return s;
    }
}
