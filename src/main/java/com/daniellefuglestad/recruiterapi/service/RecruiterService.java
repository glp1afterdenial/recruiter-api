package com.daniellefuglestad.recruiterapi.service;

import com.daniellefuglestad.recruiterapi.data.RecruiterDataLoader;
import com.daniellefuglestad.recruiterapi.model.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RecruiterService {

    private static final List<String> VALID_CATEGORIES = List.of("frontend", "backend", "devops");

    private final RecruiterDataLoader dataLoader;

    public RecruiterService(RecruiterDataLoader dataLoader) {
        this.dataLoader = dataLoader;
    }

    public Profile getProfile() {
        return dataLoader.getProfile();
    }

    public List<Experience> getExperience() {
        return dataLoader.getExperience();
    }

    public List<Education> getEducation() {
        return dataLoader.getEducation();
    }

    public List<Skill> getSkills(String category) {
        if (category != null) {
            String lower = category.toLowerCase();
            if (!VALID_CATEGORIES.contains(lower)) {
                throw new IllegalArgumentException(
                    "category must be one of: frontend, backend, devops");
            }
            return dataLoader.getSkills().stream()
                .filter(s -> s.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
        }
        return dataLoader.getSkills();
    }

    public List<Project> getProjects() {
        return dataLoader.getProjects();
    }

    public List<BlogPost> getBlog() {
        return dataLoader.getBlog();
    }

    public ResumeInfo getResumeInfo() {
        return dataLoader.getResumeInfo();
    }

    public OverviewResponse getOverview() {
        return new OverviewResponse(
            dataLoader.getProfile(),
            dataLoader.getExperience(),
            dataLoader.getEducation(),
            dataLoader.getSkills(),
            dataLoader.getProjects(),
            dataLoader.getBlog(),
            dataLoader.getResumeInfo()
        );
    }
}
