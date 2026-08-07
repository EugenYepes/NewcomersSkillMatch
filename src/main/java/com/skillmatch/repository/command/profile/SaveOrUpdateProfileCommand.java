package com.skillmatch.repository.command.profile;

import com.skillmatch.domain.Profile;
import com.skillmatch.repository.command.DAOCommand;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * Command Bean: saves or updates a profile using transactions.
 */
public class SaveOrUpdateProfileCommand implements DAOCommand<Void> {

    private final Profile profile;

    public SaveOrUpdateProfileCommand(Profile profile) {
        this.profile = profile;
    }

    @Override
    public Void execute(Connection connection) throws SQLException {
        boolean originalAutoCommit = connection.getAutoCommit();
        try {
            connection.setAutoCommit(false);
            
            // 1. Insert or Update profile table
            String profileSql = "INSERT INTO profiles (user_id, location, resume_base64) VALUES (?, ?, ?) " +
                                "ON DUPLICATE KEY UPDATE location = VALUES(location), resume_base64 = VALUES(resume_base64)";
            try (PreparedStatement pstmt = connection.prepareStatement(profileSql)) {
                pstmt.setLong(1, profile.getUserId());
                pstmt.setString(2, profile.getLocation());
                pstmt.setString(3, profile.getResumeBase64());
                pstmt.executeUpdate();
            }

            // 1.5 Clear and Insert user_education
            try (PreparedStatement delEdu = connection.prepareStatement("DELETE FROM user_education WHERE user_id = ?")) {
                delEdu.setLong(1, profile.getUserId());
                delEdu.executeUpdate();
            }
            if (profile.getEducation() != null && !profile.getEducation().isEmpty()) {
                String eduSql = "INSERT INTO user_education (user_id, education) VALUES (?, ?)";
                try (PreparedStatement insEdu = connection.prepareStatement(eduSql)) {
                    for (String edu : profile.getEducation()) {
                        insEdu.setLong(1, profile.getUserId());
                        insEdu.setString(2, edu.trim());
                        insEdu.addBatch();
                    }
                    insEdu.executeBatch();
                }
            }

            // 2. Clear and Insert user_skills
            try (PreparedStatement delSkills = connection.prepareStatement("DELETE FROM user_skills WHERE user_id = ?")) {
                delSkills.setLong(1, profile.getUserId());
                delSkills.executeUpdate();
            }
            if (profile.getSkills() != null && !profile.getSkills().isEmpty()) {
                String skillSql = "INSERT INTO user_skills (user_id, skill) VALUES (?, ?)";
                try (PreparedStatement insSkills = connection.prepareStatement(skillSql)) {
                    for (String skill : profile.getSkills()) {
                        insSkills.setLong(1, profile.getUserId());
                        insSkills.setString(2, skill.trim());
                        insSkills.addBatch();
                    }
                    insSkills.executeBatch();
                }
            }

            // 3. Clear and Insert user_languages
            try (PreparedStatement delLangs = connection.prepareStatement("DELETE FROM user_languages WHERE user_id = ?")) {
                delLangs.setLong(1, profile.getUserId());
                delLangs.executeUpdate();
            }
            if (profile.getLanguages() != null && !profile.getLanguages().isEmpty()) {
                String langSql = "INSERT INTO user_languages (user_id, language) VALUES (?, ?)";
                try (PreparedStatement insLangs = connection.prepareStatement(langSql)) {
                    for (String language : profile.getLanguages()) {
                        insLangs.setLong(1, profile.getUserId());
                        insLangs.setString(2, language.trim());
                        insLangs.addBatch();
                    }
                    insLangs.executeBatch();
                }
            }

            connection.commit();
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            connection.setAutoCommit(originalAutoCommit);
        }
        return null;
    }
}
