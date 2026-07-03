package com.skillmatch.repository;

import com.skillmatch.domain.Application;
import com.skillmatch.domain.ApplicationStatus;
import com.skillmatch.repository.util.DBConnection;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ApplicationRepositoryImpl implements ApplicationRepository {

    @Override
    public void save(Application application) {
        String sql = "INSERT INTO applications (user_id, job_id, status, applied_at, reminder_date) VALUES (?, ?, ?, ?, ?)";
        try {
            Connection conn = DBConnection.getInstance().getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
            pstmt.setLong(1, application.getUserId());
            pstmt.setLong(2, application.getJobId());
            pstmt.setString(3, application.getStatus().name());
            pstmt.setTimestamp(4, application.getAppliedAt());
            pstmt.setDate(5, application.getReminderDate());

            pstmt.executeUpdate();

            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                application.setId(rs.getLong(1));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error saving application", e);
        }
    }

    @Override
    public void updateReminderDate(Long applicationId, Date reminderDate) {
        String sql = "UPDATE applications SET reminder_date = ? WHERE id = ?";
        try {
            Connection conn = DBConnection.getInstance().getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setDate(1, reminderDate);
            pstmt.setLong(2, applicationId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error updating reminder date", e);
        }
    }

    @Override
    public List<Application> findByUserId(Long userId) {
        List<Application> applications = new ArrayList<>();
        String sql = "SELECT id, user_id, job_id, status, applied_at, reminder_date FROM applications WHERE user_id = ?";
        try {
            Connection conn = DBConnection.getInstance().getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setLong(1, userId);
            
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Application app = new Application();
                app.setId(rs.getLong("id"));
                app.setUserId(rs.getLong("user_id"));
                app.setJobId(rs.getLong("job_id"));
                app.setStatus(ApplicationStatus.valueOf(rs.getString("status")));
                app.setAppliedAt(rs.getTimestamp("applied_at"));
                app.setReminderDate(rs.getDate("reminder_date"));
                applications.add(app);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error finding applications by user id", e);
        }
        return applications;
    }

    @Override
    public boolean hasApplied(Long userId, Long jobId) {
        String sql = "SELECT count(*) FROM applications WHERE user_id = ? AND job_id = ?";
        try {
            Connection conn = DBConnection.getInstance().getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setLong(1, userId);
            pstmt.setLong(2, jobId);
            
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error checking application existence", e);
        }
        return false;
    }

    @Override
    public int countByUserId(Long userId) {
        String sql = "SELECT count(*) FROM applications WHERE user_id = ?";
        try {
            Connection conn = DBConnection.getInstance().getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setLong(1, userId);
            
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error counting applications for user", e);
        }
        return 0;
    }
}
