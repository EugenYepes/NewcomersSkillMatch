package com.skillmatch.domain;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ProfileBuilder {
    private Long userId;
    private List<String> skills = new ArrayList<>();
    private List<String> education = new ArrayList<>();
    private List<String> languages = new ArrayList<>();
    private String location;
    private String resumeBase64;

    public ProfileBuilder withUserId(Long userId) {
        this.userId = userId;
        return this;
    }

    public ProfileBuilder withSkills(List<String> skills) {
        this.skills = skills;
        return this;
    }
    
    public ProfileBuilder withSkills(String[] skillsArr) {
        if (skillsArr != null) {
            this.skills = Arrays.asList(skillsArr);
        }
        return this;
    }

    public ProfileBuilder withEducation(List<String> education) {
        this.education = education;
        return this;
    }

    public ProfileBuilder withEducation(String[] educationArr) {
        if (educationArr != null) {
            this.education = Arrays.asList(educationArr);
        }
        return this;
    }

    public ProfileBuilder withLanguages(List<String> languages) {
        this.languages = languages;
        return this;
    }

    public ProfileBuilder withLanguages(String[] languagesArr) {
        if (languagesArr != null) {
            this.languages = Arrays.asList(languagesArr);
        }
        return this;
    }

    public ProfileBuilder withLocation(String location) {
        this.location = location;
        return this;
    }

    public ProfileBuilder withResumeBase64(String resumeBase64) {
        this.resumeBase64 = resumeBase64;
        return this;
    }

    public Profile build() {
        Profile profile = new Profile();
        profile.setUserId(this.userId);
        profile.setSkills(this.skills);
        profile.setEducation(this.education);
        profile.setLanguages(this.languages);
        profile.setLocation(this.location);
        profile.setResumeBase64(this.resumeBase64);
        return profile;
    }
}
