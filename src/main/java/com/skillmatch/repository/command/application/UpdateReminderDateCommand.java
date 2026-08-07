package com.skillmatch.repository.command.application;

import com.skillmatch.repository.command.DAOCommand;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * Command Bean: updates the reminder date on an existing application.
 */
public class UpdateReminderDateCommand implements DAOCommand<Void> {

    private final Long applicationId;
    private final Date reminderDate;

    public UpdateReminderDateCommand(Long applicationId, Date reminderDate) {
        this.applicationId = applicationId;
        this.reminderDate = reminderDate;
    }

    @Override
    public Void execute(Connection connection) throws SQLException {
        String sql = "UPDATE applications SET reminder_date = ? WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setDate(1, reminderDate);
            pstmt.setLong(2, applicationId);
            pstmt.executeUpdate();
        }
        return null;
    }
}
