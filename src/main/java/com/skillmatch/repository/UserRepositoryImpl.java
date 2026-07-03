package com.skillmatch.repository;

import com.skillmatch.domain.Role;
import com.skillmatch.domain.User;
import com.skillmatch.domain.UserFactory;
import com.skillmatch.repository.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserRepositoryImpl implements UserRepository {

    @Override
    public void save(User user) {
        String sql = "INSERT INTO users (email, name, password, role, email_validated) VALUES (?, ?, ?, ?, ?)";
        try {
            Connection conn = DBConnection.getInstance().getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
            pstmt.setString(1, user.getEmail());
            pstmt.setString(2, user.getName());
            pstmt.setString(3, user.getPassword());
            pstmt.setString(4, user.getRole().name());
            pstmt.setBoolean(5, user.isEmailValidated());
            
            pstmt.executeUpdate();
            
            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                user.setId(rs.getLong(1));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error saving user", e);
        }
    }

    @Override
    public User findByEmail(String email) {
        String sql = "SELECT id, email, name, password, role, email_validated FROM users WHERE email = ?";
        try {
            Connection conn = DBConnection.getInstance().getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, email);
            
            ResultSet rs = pstmt.executeQuery();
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
        } catch (SQLException e) {
            throw new RuntimeException("Error finding user by email", e);
        }
        return null;
    }

    @Override
    public java.util.List<User> findAllNewcomers() {
        java.util.List<User> newcomers = new java.util.ArrayList<>();
        String sql = "SELECT id, email, name, password, role, email_validated FROM users WHERE role = 'NEWCOMER'";
        try {
            Connection conn = DBConnection.getInstance().getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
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
        } catch (SQLException e) {
            throw new RuntimeException("Error finding all newcomers", e);
        }
        return newcomers;
    }

    @Override
    public void updateEmailValidation(Long userId, boolean status) {
        String sql = "UPDATE users SET email_validated = ? WHERE id = ?";
        try {
            Connection conn = DBConnection.getInstance().getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setBoolean(1, status);
            pstmt.setLong(2, userId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error updating email validation status", e);
        }
    }

    @Override
    public void updatePassword(String email, String hashedPassword) {
        String sql = "UPDATE users SET password = ? WHERE email = ?";
        try {
            Connection conn = DBConnection.getInstance().getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, hashedPassword);
            pstmt.setString(2, email);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error updating password", e);
        }
    }
}
