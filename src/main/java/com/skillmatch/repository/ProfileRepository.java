package com.skillmatch.repository;

import com.skillmatch.domain.Profile;

public interface ProfileRepository {
    void saveOrUpdate(Profile profile);
    Profile findByUserId(Long userId);
}
