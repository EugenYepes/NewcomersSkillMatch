package com.skillmatch.domain;

import java.util.List;

public interface RecommendationStrategy {
    List<JobPosting> recommend(Profile profile, List<JobPosting> availableJobs);
}
