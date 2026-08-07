package com.skillmatch.repository.command.application;

import com.skillmatch.domain.Application;
import com.skillmatch.repository.command.DAOCommand;

import java.sql.*;

/**
 * Command Bean: inserts a new application and populates its generated primary key.
 */
public class SaveApplicationCommand implements DAOCommand<Void> {

    private final Application application;

    public SaveApplicationCommand(Application application) {
        this.application = application;
    }

    @Override
    public Void execute(Connection connection) throws SQLException {
        String sql = "INSERT INTO applications (user_id, job_id, status, applied_at, reminder_date) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setLong(1, application.getUserId());
            pstmt.setLong(2, application.getJobId());
            pstmt.setString(3, application.getStatus().name());
            pstmt.setTimestamp(4, application.getAppliedAt());
            pstmt.setDate(5, application.getReminderDate());
            pstmt.executeUpdate();

            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) {
                    application.setId(rs.getLong(1));
                }
            }
        }
        return null;
    }
}
