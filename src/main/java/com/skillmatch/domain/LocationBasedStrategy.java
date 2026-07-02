package com.skillmatch.domain;

import java.util.ArrayList;
import java.util.List;

public class LocationBasedStrategy implements RecommendationStrategy {

    @Override
    public List<JobPosting> recommend(Profile profile, List<JobPosting> availableJobs) {
        if (profile == null || profile.getLocation() == null || profile.getLocation().trim().isEmpty()) {
            return new ArrayList<>(availableJobs);
        }

        List<JobPosting> result = new ArrayList<>();
        String profileLoc = profile.getLocation().trim();
        
        for (JobPosting job : availableJobs) {
            if (job.getLocation() != null && job.getLocation().equalsIgnoreCase(profileLoc)) {
                result.add(job);
            }
        }
        
        return result;
    }
}
