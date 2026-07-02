package com.skillmatch.service;

import com.skillmatch.domain.Profile;
import com.skillmatch.domain.ProfileBuilder;
import com.skillmatch.repository.ProfileRepository;
import com.skillmatch.repository.ProfileRepositoryImpl;

public class ProfileService {
    
    private ProfileRepository profileRepository;

    public ProfileService() {
        this.profileRepository = new ProfileRepositoryImpl();
    }

    public void updateProfile(Long userId, String[] skills, String[] education, String[] languages, String location) {
        Profile profile = new ProfileBuilder()
                .withUserId(userId)
                .withSkills(skills)
                .withEducation(education)
                .withLanguages(languages)
                .withLocation(location)
                .build();
                
        profileRepository.saveOrUpdate(profile);
    }
    
    public Profile getProfile(Long userId) {
        return profileRepository.findByUserId(userId);
    }
}
