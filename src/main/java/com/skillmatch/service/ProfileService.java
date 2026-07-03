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

    public void updateProfile(Long userId, String[] skills, String[] education, String[] languages, String location, String resumeBase64) {
        Profile profile = new ProfileBuilder()
                .withUserId(userId)
                .withSkills(skills)
                .withEducation(education)
                .withLanguages(languages)
                .withLocation(location)
                .withResumeBase64(resumeBase64)
                .build();
                
        profileRepository.saveOrUpdate(profile);
    }
    
    public Profile getProfile(Long userId) {
        return profileRepository.findByUserId(userId);
    }
}
