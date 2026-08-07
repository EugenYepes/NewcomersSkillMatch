package com.skillmatch.repository.command.user;

import com.skillmatch.repository.command.DAOCommand;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * Command Bean: updates the email validation status of a user.
 */
public class UpdateEmailValidationCommand implements DAOCommand<Void> {

    private final Long userId;
    private final boolean status;

    public UpdateEmailValidationCommand(Long userId, boolean status) {
        this.userId = userId;
        this.status = status;
    }

    @Override
    public Void execute(Connection connection) throws SQLException {
        String sql = "UPDATE users SET email_validated = ? WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setBoolean(1, status);
            pstmt.setLong(2, userId);
            pstmt.executeUpdate();
        }
        return null;
    }
}
