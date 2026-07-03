package com.skillmatch.repository;

import com.skillmatch.repository.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AnalyticsRepositoryImpl implements AnalyticsRepository {

    @Override
    public void logJobTypeView(String jobType) {
        if (jobType == null || jobType.trim().isEmpty()) return;
        String sql = "INSERT INTO job_views (job_type, views) VALUES (?, 1) " +
                     "ON DUPLICATE KEY UPDATE views = views + 1";
        try {
            Connection conn = DBConnection.getInstance().getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, jobType.trim());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error logging job view: " + e.getMessage());
        }
    }

    @Override
    public Map<String, Integer> getMostViewedJobTypes() {
        Map<String, Integer> views = new HashMap<>();
        String sql = "SELECT job_type, views FROM job_views ORDER BY views DESC";
        try {
            Connection conn = DBConnection.getInstance().getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                views.put(rs.getString("job_type"), rs.getInt("views"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return views;
    }

    @Override
    public void logCounselorActivity(Long counselorId, String action) {
        String sql = "INSERT INTO counselor_activity (counselor_id, action) VALUES (?, ?)";
        try {
            Connection conn = DBConnection.getInstance().getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setLong(1, counselorId);
            pstmt.setString(2, action);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error logging counselor activity: " + e.getMessage());
        }
    }

    @Override
    public List<String> getCounselorActivities() {
        List<String> activities = new ArrayList<>();
        String sql = "SELECT u.name, c.action, c.timestamp FROM counselor_activity c " +
                     "JOIN users u ON c.counselor_id = u.id ORDER BY c.timestamp DESC LIMIT 50";
        try {
            Connection conn = DBConnection.getInstance().getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                activities.add(rs.getString("name") + " performed action: " + 
                               rs.getString("action") + " at " + rs.getTimestamp("timestamp"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return activities;
    }
}
