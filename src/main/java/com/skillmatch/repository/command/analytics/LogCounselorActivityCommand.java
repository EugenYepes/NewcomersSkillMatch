package com.skillmatch.repository.command.analytics;

import com.skillmatch.repository.command.DAOCommand;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * Command Bean: logs a counselor activity.
 */
public class LogCounselorActivityCommand implements DAOCommand<Void> {

    private final Long counselorId;
    private final String action;

    public LogCounselorActivityCommand(Long counselorId, String action) {
        this.counselorId = counselorId;
        this.action = action;
    }

    @Override
    public Void execute(Connection connection) throws SQLException {
        String sql = "INSERT INTO counselor_activity (counselor_id, action) VALUES (?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setLong(1, counselorId);
            pstmt.setString(2, action);
            pstmt.executeUpdate();
        }
        return null;
    }
}
