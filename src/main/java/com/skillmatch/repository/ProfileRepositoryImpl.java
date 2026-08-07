package com.skillmatch.repository;

import com.skillmatch.domain.Profile;
import com.skillmatch.repository.command.DAOCommand;
import com.skillmatch.repository.command.profile.FindProfileByUserIdCommand;
import com.skillmatch.repository.command.profile.SaveOrUpdateProfileCommand;
import com.skillmatch.repository.util.DBConnection;

import java.sql.Connection;
import java.sql.SQLException;

public class ProfileRepositoryImpl implements ProfileRepository {

    @Override
    public void saveOrUpdate(Profile profile) {
        executeCommand(new SaveOrUpdateProfileCommand(profile));
    }

    @Override
    public Profile findByUserId(Long userId) {
        return executeCommand(new FindProfileByUserIdCommand(userId));
    }

    private <T> T executeCommand(DAOCommand<T> command) {
        try (Connection conn = DBConnection.getInstance().getConnection()) {
            return command.execute(conn);
        } catch (SQLException e) {
            throw new RuntimeException("Database operation failed: " + command.getClass().getSimpleName(), e);
        }
    }
}
