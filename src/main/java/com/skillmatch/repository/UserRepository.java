package com.skillmatch.repository;

import com.skillmatch.domain.User;

public interface UserRepository {
    void save(User user);
    User findByEmail(String email);
}
