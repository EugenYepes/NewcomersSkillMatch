package com.skillmatch.repository.command.application;

import com.skillmatch.repository.command.DAOCommand;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Command Bean: checks whether a user has already applied to a specific job.
 */
public class HasAppliedCommand implements DAOCommand<Boolean> {

    private final Long userId;
    private final Long jobId;

    public HasAppliedCommand(Long userId, Long jobId) {
        this.userId = userId;
        this.jobId = jobId;
    }

    @Override
    public Boolean execute(Connection connection) throws SQLException {
        String sql = "SELECT count(*) FROM applications WHERE user_id = ? AND job_id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setLong(1, userId);
            pstmt.setLong(2, jobId);
            try (ResultSet rs = pstmt.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }
}
