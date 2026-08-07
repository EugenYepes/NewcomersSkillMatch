package com.skillmatch.repository;

import com.skillmatch.domain.User;
import com.skillmatch.repository.command.DAOCommand;
import com.skillmatch.repository.command.user.*;
import com.skillmatch.repository.util.DBConnection;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class UserRepositoryImpl implements UserRepository {

    @Override
    public void save(User user) {
        executeCommand(new SaveUserCommand(user));
    }

    @Override
    public User findByEmail(String email) {
        return executeCommand(new FindUserByEmailCommand(email));
    }

    @Override
    public List<User> findAllNewcomers() {
        return executeCommand(new FindAllNewcomersCommand());
    }

    @Override
    public void updateEmailValidation(Long userId, boolean status) {
        executeCommand(new UpdateEmailValidationCommand(userId, status));
    }

    @Override
    public void updatePassword(String email, String hashedPassword) {
        executeCommand(new UpdatePasswordCommand(email, hashedPassword));
    }

    private <T> T executeCommand(DAOCommand<T> command) {
        try (Connection conn = DBConnection.getInstance().getConnection()) {
            return command.execute(conn);
        } catch (SQLException e) {
            throw new RuntimeException("Database operation failed: " + command.getClass().getSimpleName(), e);
        }
    }
}
