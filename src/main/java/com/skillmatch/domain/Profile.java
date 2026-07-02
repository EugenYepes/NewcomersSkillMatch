package com.skillmatch.domain;

import java.util.ArrayList;
import java.util.List;

public class Profile {
    private Long userId;
    private List<String> skills;
    private List<String> education;
    private List<String> languages;
    private String location;

    public Profile() {
        this.skills = new ArrayList<>();
        this.education = new ArrayList<>();
        this.languages = new ArrayList<>();
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public List<String> getSkills() {
        return skills;
    }

    public void setSkills(List<String> skills) {
        this.skills = skills;
    }

    public List<String> getEducation() {
        return education;
    }

    public void setEducation(List<String> education) {
        this.education = education;
    }

    public List<String> getLanguages() {
        return languages;
    }

    public void setLanguages(List<String> languages) {
        this.languages = languages;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}
