package com.skillmatch.repository.command.user;

import com.skillmatch.domain.Role;
import com.skillmatch.domain.User;
import com.skillmatch.domain.UserFactory;
import com.skillmatch.repository.command.DAOCommand;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Command Bean: finds a user by their email address.
 */
public class FindUserByEmailCommand implements DAOCommand<User> {

    private final String email;

    public FindUserByEmailCommand(String email) {
        this.email = email;
    }

    @Override
    public User execute(Connection connection) throws SQLException {
        String sql = "SELECT id, email, name, password, role, email_validated FROM users WHERE email = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, email);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    User user = UserFactory.createUser(
                            rs.getString("email"),
                            rs.getString("name"),
                            rs.getString("password"),
                            Role.valueOf(rs.getString("role"))
                    );
                    user.setId(rs.getLong("id"));
                    user.setEmailValidated(rs.getBoolean("email_validated"));
                    return user;
                }
            }
        }
        return null;
    }
}
