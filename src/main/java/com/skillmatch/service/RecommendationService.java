package com.skillmatch.service;

import com.skillmatch.domain.*;
import com.skillmatch.repository.JobRepository;
import com.skillmatch.repository.ProfileRepository;

import java.util.List;

public class RecommendationService {

    private final JobRepository jobRepository;
    private final ProfileRepository profileRepository;

    public RecommendationService(JobRepository jobRepository, ProfileRepository profileRepository) {
        this.jobRepository = jobRepository;
        this.profileRepository = profileRepository;
    }

    public List<JobPosting> getRecommendations(Long targetUserId, String strategyType, String filterLoc, String filterType, String filterLang) {
        Profile profile = null;
        if (targetUserId != null) {
            profile = profileRepository.findByUserId(targetUserId);
        }
        
        // Fetch base filtered jobs
        List<JobPosting> availableJobs = jobRepository.findFilteredJobs(filterLoc, filterType, filterLang);
        
        // Select Strategy
        RecommendationStrategy strategy;
        if ("LOCATION".equalsIgnoreCase(strategyType)) {
            strategy = new LocationBasedStrategy();
        } else {
            // Default to SkillBased
            strategy = new SkillBasedStrategy();
        }
        
        RecommendationEngine engine = new RecommendationEngine(strategy);
        return engine.executeStrategy(profile, availableJobs);
    }
}
