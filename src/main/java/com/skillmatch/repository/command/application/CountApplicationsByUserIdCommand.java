package com.skillmatch.repository.command.application;

import com.skillmatch.repository.command.DAOCommand;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Command Bean: counts the total number of applications submitted by a given user.
 */
public class CountApplicationsByUserIdCommand implements DAOCommand<Integer> {

    private final Long userId;

    public CountApplicationsByUserIdCommand(Long userId) {
        this.userId = userId;
    }

    @Override
    public Integer execute(Connection connection) throws SQLException {
        String sql = "SELECT count(*) FROM applications WHERE user_id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setLong(1, userId);
            try (ResultSet rs = pstmt.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        }
    }
}
