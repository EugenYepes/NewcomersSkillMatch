package com.skillmatch.repository.command.user;

import com.skillmatch.domain.Role;
import com.skillmatch.domain.User;
import com.skillmatch.domain.UserFactory;
import com.skillmatch.repository.command.DAOCommand;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Command Bean: retrieves all users with the NEWCOMER role.
 */
public class FindAllNewcomersCommand implements DAOCommand<List<User>> {

    @Override
    public List<User> execute(Connection connection) throws SQLException {
        List<User> newcomers = new ArrayList<>();
        String sql = "SELECT id, email, name, password, role, email_validated FROM users WHERE role = 'NEWCOMER'";
        try (PreparedStatement pstmt = connection.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                User user = UserFactory.createUser(
                        rs.getString("email"),
                        rs.getString("name"),
                        rs.getString("password"),
                        Role.valueOf(rs.getString("role"))
                );
                user.setId(rs.getLong("id"));
                user.setEmailValidated(rs.getBoolean("email_validated"));
                newcomers.add(user);
            }
        }
        return newcomers;
    }
}
