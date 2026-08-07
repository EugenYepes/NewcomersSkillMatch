package com.skillmatch.repository.command.analytics;

import com.skillmatch.repository.command.DAOCommand;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Command Bean: gets recent counselor activities.
 */
public class GetCounselorActivitiesCommand implements DAOCommand<List<String>> {

    @Override
    public List<String> execute(Connection connection) throws SQLException {
        List<String> activities = new ArrayList<>();
        String sql = "SELECT u.name, c.action, c.timestamp FROM counselor_activity c " +
                     "JOIN users u ON c.counselor_id = u.id ORDER BY c.timestamp DESC LIMIT 50";
        try (PreparedStatement pstmt = connection.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                activities.add(rs.getString("name") + " performed action: " + 
                               rs.getString("action") + " at " + rs.getTimestamp("timestamp"));
            }
        }
        return activities;
    }
}
