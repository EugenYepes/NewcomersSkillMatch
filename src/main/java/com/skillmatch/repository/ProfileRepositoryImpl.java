package com.skillmatch.repository;

import com.skillmatch.domain.Profile;
import com.skillmatch.domain.ProfileBuilder;
import com.skillmatch.repository.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProfileRepositoryImpl implements ProfileRepository {

    @Override
    public void saveOrUpdate(Profile profile) {
        Connection conn = DBConnection.getInstance().getConnection();
        try {
            conn.setAutoCommit(false);
            
            // 1. Insert or Update profile table
            String profileSql = "INSERT INTO profiles (user_id, location, resume_base64) VALUES (?, ?, ?) " +
                                "ON DUPLICATE KEY UPDATE location = VALUES(location), resume_base64 = VALUES(resume_base64)";
            try (PreparedStatement pstmt = conn.prepareStatement(profileSql)) {
                pstmt.setLong(1, profile.getUserId());
                pstmt.setString(2, profile.getLocation());
                pstmt.setString(3, profile.getResumeBase64());
                pstmt.executeUpdate();
            }

            // 1.5 Clear and Insert user_education
            try (PreparedStatement delEdu = conn.prepareStatement("DELETE FROM user_education WHERE user_id = ?")) {
                delEdu.setLong(1, profile.getUserId());
                delEdu.executeUpdate();
            }
            if (profile.getEducation() != null && !profile.getEducation().isEmpty()) {
                String eduSql = "INSERT INTO user_education (user_id, education) VALUES (?, ?)";
                try (PreparedStatement insEdu = conn.prepareStatement(eduSql)) {
                    for (String edu : profile.getEducation()) {
                        insEdu.setLong(1, profile.getUserId());
                        insEdu.setString(2, edu.trim());
                        insEdu.addBatch();
                    }
                    insEdu.executeBatch();
                }
            }

            // 2. Clear and Insert user_skills
            try (PreparedStatement delSkills = conn.prepareStatement("DELETE FROM user_skills WHERE user_id = ?")) {
                delSkills.setLong(1, profile.getUserId());
                delSkills.executeUpdate();
            }
            if (profile.getSkills() != null && !profile.getSkills().isEmpty()) {
                String skillSql = "INSERT INTO user_skills (user_id, skill) VALUES (?, ?)";
                try (PreparedStatement insSkills = conn.prepareStatement(skillSql)) {
                    for (String skill : profile.getSkills()) {
                        insSkills.setLong(1, profile.getUserId());
                        insSkills.setString(2, skill.trim());
                        insSkills.addBatch();
                    }
                    insSkills.executeBatch();
                }
            }

            // 3. Clear and Insert user_languages
            try (PreparedStatement delLangs = conn.prepareStatement("DELETE FROM user_languages WHERE user_id = ?")) {
                delLangs.setLong(1, profile.getUserId());
                delLangs.executeUpdate();
            }
            if (profile.getLanguages() != null && !profile.getLanguages().isEmpty()) {
                String langSql = "INSERT INTO user_languages (user_id, language) VALUES (?, ?)";
                try (PreparedStatement insLangs = conn.prepareStatement(langSql)) {
                    for (String language : profile.getLanguages()) {
                        insLangs.setLong(1, profile.getUserId());
                        insLangs.setString(2, language.trim());
                        insLangs.addBatch();
                    }
                    insLangs.executeBatch();
                }
            }

            conn.commit();
        } catch (SQLException e) {
            try {
                conn.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            throw new RuntimeException("Error saving or updating profile", e);
        } finally {
            try {
                conn.setAutoCommit(true);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public Profile findByUserId(Long userId) {
        Connection conn = DBConnection.getInstance().getConnection();
        ProfileBuilder builder = new ProfileBuilder().withUserId(userId);
        boolean found = false;

        try {
            // 1. Fetch Profile
            String profileSql = "SELECT location, resume_base64 FROM profiles WHERE user_id = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(profileSql)) {
                pstmt.setLong(1, userId);
                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        found = true;
                        builder.withLocation(rs.getString("location"));
                        builder.withResumeBase64(rs.getString("resume_base64"));
                    }
                }
            }

            if (!found) {
                return null;
            }

            // 1.5 Fetch Education
            List<String> educations = new ArrayList<>();
            String eduSql = "SELECT education FROM user_education WHERE user_id = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(eduSql)) {
                pstmt.setLong(1, userId);
                try (ResultSet rs = pstmt.executeQuery()) {
                    while (rs.next()) {
                        educations.add(rs.getString("education"));
                    }
                }
            }
            builder.withEducation(educations);

            // 2. Fetch Skills
            List<String> skills = new ArrayList<>();
            String skillSql = "SELECT skill FROM user_skills WHERE user_id = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(skillSql)) {
                pstmt.setLong(1, userId);
                try (ResultSet rs = pstmt.executeQuery()) {
                    while (rs.next()) {
                        skills.add(rs.getString("skill"));
                    }
                }
            }
            builder.withSkills(skills);

            // 3. Fetch Languages
            List<String> languages = new ArrayList<>();
            String langSql = "SELECT language FROM user_languages WHERE user_id = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(langSql)) {
                pstmt.setLong(1, userId);
                try (ResultSet rs = pstmt.executeQuery()) {
                    while (rs.next()) {
                        languages.add(rs.getString("language"));
                    }
                }
            }
            builder.withLanguages(languages);

            return builder.build();
        } catch (SQLException e) {
            throw new RuntimeException("Error finding profile by userId", e);
        }
    }
}
