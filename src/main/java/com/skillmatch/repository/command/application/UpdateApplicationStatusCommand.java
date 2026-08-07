package com.skillmatch.repository.command.application;

import com.skillmatch.domain.ApplicationStatus;
import com.skillmatch.repository.command.DAOCommand;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * Command Bean: updates the status of an existing application.
 * Enables counselors to move applications through the review workflow
 * (e.g. PENDING → ACCEPTED or REJECTED).
 */
public class UpdateApplicationStatusCommand implements DAOCommand<Void> {

    private final Long applicationId;
    private final ApplicationStatus status;

    public UpdateApplicationStatusCommand(Long applicationId, ApplicationStatus status) {
        this.applicationId = applicationId;
        this.status = status;
    }

    @Override
    public Void execute(Connection connection) throws SQLException {
        String sql = "UPDATE applications SET status = ? WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, status.name());
            pstmt.setLong(2, applicationId);
            pstmt.executeUpdate();
        }
        return null;
    }
}
