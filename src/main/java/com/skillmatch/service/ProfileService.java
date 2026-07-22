package com.skillmatch.service;

import com.skillmatch.domain.Profile;
import com.skillmatch.domain.ProfileBuilder;
import com.skillmatch.repository.ProfileRepository;

public class ProfileService {
    
    private final ProfileRepository profileRepository;

    public ProfileService(ProfileRepository profileRepository) {
        this.profileRepository = profileRepository;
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
