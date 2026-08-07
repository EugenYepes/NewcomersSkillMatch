package com.skillmatch.repository.command.user;

import com.skillmatch.domain.User;
import com.skillmatch.repository.command.DAOCommand;

import java.sql.*;

/**
 * Command Bean: persists a new User and populates its generated primary key.
 */
public class SaveUserCommand implements DAOCommand<Void> {

    private final User user;

    public SaveUserCommand(User user) {
        this.user = user;
    }

    @Override
    public Void execute(Connection connection) throws SQLException {
        String sql = "INSERT INTO users (email, name, password, role, email_validated) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, user.getEmail());
            pstmt.setString(2, user.getName());
            pstmt.setString(3, user.getPassword());
            pstmt.setString(4, user.getRole().name());
            pstmt.setBoolean(5, user.isEmailValidated());
            pstmt.executeUpdate();

            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) {
                    user.setId(rs.getLong(1));
                }
            }
        }
        return null;
    }
}
