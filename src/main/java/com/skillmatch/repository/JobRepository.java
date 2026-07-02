package com.skillmatch.repository;

import com.skillmatch.domain.JobPosting;
import java.util.List;

public interface JobRepository {
    List<JobPosting> findFilteredJobs(String location, String jobType, String language);
}
