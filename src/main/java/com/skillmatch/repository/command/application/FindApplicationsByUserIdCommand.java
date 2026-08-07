package com.skillmatch.repository.command.application;

import com.skillmatch.domain.Application;
import com.skillmatch.domain.ApplicationStatus;
import com.skillmatch.repository.command.DAOCommand;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Command Bean: retrieves all applications submitted by a given user.
 */
public class FindApplicationsByUserIdCommand implements DAOCommand<List<Application>> {

    private final Long userId;

    public FindApplicationsByUserIdCommand(Long userId) {
        this.userId = userId;
    }

    @Override
    public List<Application> execute(Connection connection) throws SQLException {
        List<Application> applications = new ArrayList<>();
        String sql = "SELECT id, user_id, job_id, status, applied_at, reminder_date FROM applications WHERE user_id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setLong(1, userId);
            try (ResultSet rs = pstmt.executeQuery()) {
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
            }
        }
        return applications;
    }
}
