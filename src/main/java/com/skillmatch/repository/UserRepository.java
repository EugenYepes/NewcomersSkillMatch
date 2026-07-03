package com.skillmatch.repository;

import com.skillmatch.domain.User;
import java.util.List;

public interface UserRepository {
    void save(User user);
    User findByEmail(String email);
    List<User> findAllNewcomers();
    void updateEmailValidation(Long userId, boolean status);
    void updatePassword(String email, String hashedPassword);
}
