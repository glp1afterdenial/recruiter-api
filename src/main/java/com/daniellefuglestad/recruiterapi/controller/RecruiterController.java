package com.daniellefuglestad.recruiterapi.controller;

import com.daniellefuglestad.recruiterapi.model.*;
import com.daniellefuglestad.recruiterapi.service.RecruiterService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@Tag(name = "Recruiter Info", description = "Public endpoints for Danielle Fuglestad's professional info")
public class RecruiterController {

    private final RecruiterService recruiterService;

    public RecruiterController(RecruiterService recruiterService) {
        this.recruiterService = recruiterService;
    }

    @GetMapping("/profile")
    @Operation(summary = "Get profile", description = "Returns name, title, location, email, bio, and links")
    public Profile getProfile() {
        return recruiterService.getProfile();
    }

    @GetMapping("/experience")
    @Operation(summary = "Get work history", description = "Returns all work experience entries")
    public List<Experience> getExperience() {
        return recruiterService.getExperience();
    }

    @GetMapping("/education")
    @Operation(summary = "Get education", description = "Returns degrees and institutions")
    public List<Education> getEducation() {
        return recruiterService.getEducation();
    }

    @GetMapping("/skills")
    @Operation(summary = "Get skills", description = "Returns all skills, optionally filtered by category")
    public List<Skill> getSkills(
            @Parameter(description = "Filter by category: frontend, backend, or devops")
            @RequestParam(required = false) String category) {
        return recruiterService.getSkills(category);
    }

    @GetMapping("/projects")
    @Operation(summary = "Get projects", description = "Returns portfolio projects")
    public List<Project> getProjects() {
        return recruiterService.getProjects();
    }

    @GetMapping("/blog")
    @Operation(summary = "Get blog posts", description = "Returns blog post summaries")
    public List<BlogPost> getBlog() {
        return recruiterService.getBlog();
    }

    @GetMapping("/resume")
    @Operation(summary = "Get resume info", description = "Returns resume download link and metadata")
    public ResumeInfo getResume() {
        return recruiterService.getResumeInfo();
    }

    @GetMapping("/overview")
    @Operation(summary = "Get everything", description = "Returns all sections combined in one response")
    public OverviewResponse getOverview() {
        return recruiterService.getOverview();
    }
}
