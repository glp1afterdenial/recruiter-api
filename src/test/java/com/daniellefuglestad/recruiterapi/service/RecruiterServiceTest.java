package com.daniellefuglestad.recruiterapi.service;

import com.daniellefuglestad.recruiterapi.data.RecruiterDataLoader;
import com.daniellefuglestad.recruiterapi.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RecruiterServiceTest {

    private RecruiterService service;

    @BeforeEach
    void setUp() {
        service = new RecruiterService(new RecruiterDataLoader());
    }

    // --- Profile ---

    @Test
    void getProfile_returnsNonNull() {
        Profile profile = service.getProfile();
        assertNotNull(profile);
        assertEquals("Danielle Fuglestad", profile.getName());
    }

    @Test
    void getProfile_hasAllFields() {
        Profile profile = service.getProfile();
        assertNotNull(profile.getTitle());
        assertNotNull(profile.getLocation());
        assertNotNull(profile.getEmail());
        assertNotNull(profile.getBio());
        assertNotNull(profile.getLinkedInUrl());
        assertNotNull(profile.getPortfolioUrl());
    }

    // --- Experience ---

    @Test
    void getExperience_returns6Entries() {
        List<Experience> result = service.getExperience();
        assertEquals(6, result.size());
    }

    @Test
    void getExperience_firstEntryIsCSX() {
        Experience first = service.getExperience().get(0);
        assertEquals("csx", first.getId());
        assertEquals("CSX Transportation", first.getCompany());
        assertFalse(first.getBullets().isEmpty());
    }

    @Test
    void getExperience_allEntriesHaveRequiredFields() {
        service.getExperience().forEach(exp -> {
            assertNotNull(exp.getId(), "id should not be null");
            assertNotNull(exp.getCompany(), "company should not be null");
            assertNotNull(exp.getTitle(), "title should not be null");
            assertNotNull(exp.getStartDate(), "startDate should not be null");
            assertNotNull(exp.getEndDate(), "endDate should not be null");
            assertFalse(exp.getBullets().isEmpty(), exp.getId() + " should have bullets");
        });
    }

    // --- Education ---

    @Test
    void getEducation_returns2Entries() {
        List<Education> result = service.getEducation();
        assertEquals(2, result.size());
    }

    @Test
    void getEducation_firstIsBSInfoScience() {
        Education first = service.getEducation().get(0);
        assertEquals("B.S.", first.getDegree());
        assertEquals("Information Science", first.getField());
        assertEquals("Magna Cum Laude", first.getHonors());
    }

    @Test
    void getEducation_secondIsBApsychology() {
        Education second = service.getEducation().get(1);
        assertEquals("B.A.", second.getDegree());
        assertEquals("Psychology", second.getField());
    }

    // --- Skills ---

    @Test
    void getSkills_noFilter_returnsAll() {
        List<Skill> result = service.getSkills(null);
        assertTrue(result.size() >= 27);
    }

    @Test
    void getSkills_filterByFrontend_returnsOnlyFrontend() {
        List<Skill> result = service.getSkills("frontend");
        assertFalse(result.isEmpty());
        assertTrue(result.stream().allMatch(s -> "frontend".equals(s.getCategory())));
    }

    @Test
    void getSkills_filterByBackend_returnsOnlyBackend() {
        List<Skill> result = service.getSkills("backend");
        assertFalse(result.isEmpty());
        assertTrue(result.stream().allMatch(s -> "backend".equals(s.getCategory())));
    }

    @Test
    void getSkills_filterByDevops_returnsOnlyDevops() {
        List<Skill> result = service.getSkills("devops");
        assertFalse(result.isEmpty());
        assertTrue(result.stream().allMatch(s -> "devops".equals(s.getCategory())));
    }

    @Test
    void getSkills_filterCaseInsensitive() {
        List<Skill> upper = service.getSkills("FRONTEND");
        List<Skill> lower = service.getSkills("frontend");
        assertEquals(upper.size(), lower.size());
    }

    @Test
    void getSkills_invalidCategory_throws() {
        assertThrows(IllegalArgumentException.class, () -> service.getSkills("invalid"));
    }

    @Test
    void getSkills_allHaveValidProficiency() {
        service.getSkills(null).forEach(s -> {
            assertTrue(s.getProficiency() > 0 && s.getProficiency() <= 100,
                s.getName() + " proficiency should be 1-100");
            assertTrue(s.getYearsExperience() > 0,
                s.getName() + " yearsExperience should be positive");
        });
    }

    // --- Projects ---

    @Test
    void getProjects_returns3Entries() {
        List<Project> result = service.getProjects();
        assertEquals(3, result.size());
    }

    @Test
    void getProjects_allHaveRequiredFields() {
        service.getProjects().forEach(p -> {
            assertNotNull(p.getId());
            assertNotNull(p.getName());
            assertNotNull(p.getDescription());
            assertNotNull(p.getLiveUrl());
            assertFalse(p.getTags().isEmpty(), p.getId() + " should have tags");
        });
    }

    // --- Blog ---

    @Test
    void getBlog_returns5Entries() {
        List<BlogPost> result = service.getBlog();
        assertEquals(5, result.size());
    }

    @Test
    void getBlog_allHaveRequiredFields() {
        service.getBlog().forEach(b -> {
            assertNotNull(b.getId());
            assertNotNull(b.getTitle());
            assertNotNull(b.getDate());
            assertNotNull(b.getExcerpt());
            assertNotNull(b.getUrl());
            assertFalse(b.getTags().isEmpty(), b.getId() + " should have tags");
        });
    }

    // --- Resume ---

    @Test
    void getResumeInfo_returnsNonNull() {
        ResumeInfo resume = service.getResumeInfo();
        assertNotNull(resume);
        assertNotNull(resume.getDownloadUrl());
        assertNotNull(resume.getLastUpdated());
        assertEquals("PDF", resume.getFormat());
    }

    // --- Overview ---

    @Test
    void getOverview_containsAllSections() {
        OverviewResponse overview = service.getOverview();
        assertNotNull(overview.getProfile());
        assertNotNull(overview.getExperience());
        assertNotNull(overview.getEducation());
        assertNotNull(overview.getSkills());
        assertNotNull(overview.getProjects());
        assertNotNull(overview.getBlog());
        assertNotNull(overview.getResume());
    }

    @Test
    void getOverview_matchesIndividualEndpoints() {
        OverviewResponse overview = service.getOverview();
        assertEquals(service.getExperience().size(), overview.getExperience().size());
        assertEquals(service.getEducation().size(), overview.getEducation().size());
        assertEquals(service.getSkills(null).size(), overview.getSkills().size());
        assertEquals(service.getProjects().size(), overview.getProjects().size());
        assertEquals(service.getBlog().size(), overview.getBlog().size());
    }
}
