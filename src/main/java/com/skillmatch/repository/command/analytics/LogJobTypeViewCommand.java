package com.skillmatch.repository.command.analytics;

import com.skillmatch.repository.command.DAOCommand;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * Command Bean: logs a view for a specific job type.
 */
public class LogJobTypeViewCommand implements DAOCommand<Void> {

    private final String jobType;

    public LogJobTypeViewCommand(String jobType) {
        this.jobType = jobType;
    }

    @Override
    public Void execute(Connection connection) throws SQLException {
        if (jobType == null || jobType.trim().isEmpty()) return null;
        String sql = "INSERT INTO job_views (job_type, views) VALUES (?, 1) " +
                     "ON DUPLICATE KEY UPDATE views = views + 1";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, jobType.trim());
            pstmt.executeUpdate();
        }
        return null;
    }
}
