package com.skillmatch.repository.command.user;

import com.skillmatch.repository.command.DAOCommand;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * Command Bean: replaces a user's stored password hash.
 */
public class UpdatePasswordCommand implements DAOCommand<Void> {

    private final String email;
    private final String hashedPassword;

    public UpdatePasswordCommand(String email, String hashedPassword) {
        this.email = email;
        this.hashedPassword = hashedPassword;
    }

    @Override
    public Void execute(Connection connection) throws SQLException {
        String sql = "UPDATE users SET password = ? WHERE email = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, hashedPassword);
            pstmt.setString(2, email);
            pstmt.executeUpdate();
        }
        return null;
    }
}
