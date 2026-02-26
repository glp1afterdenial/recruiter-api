package com.daniellefuglestad.recruiterapi.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class RecruiterControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    // --- GET /api/profile ---

    @Test
    void getProfile_returnsOkWithFields() throws Exception {
        mockMvc.perform(get("/api/profile"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$.name", is("Danielle Fuglestad")))
            .andExpect(jsonPath("$.title").exists())
            .andExpect(jsonPath("$.location").exists())
            .andExpect(jsonPath("$.email").exists())
            .andExpect(jsonPath("$.bio").exists())
            .andExpect(jsonPath("$.linkedInUrl").exists())
            .andExpect(jsonPath("$.portfolioUrl").exists());
    }

    // --- GET /api/experience ---

    @Test
    void getExperience_returnsAllEntries() throws Exception {
        mockMvc.perform(get("/api/experience"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$", hasSize(6)))
            .andExpect(jsonPath("$[0].id", is("csx")))
            .andExpect(jsonPath("$[0].company", is("CSX Transportation")))
            .andExpect(jsonPath("$[0].bullets", hasSize(greaterThan(0))));
    }

    @Test
    void getExperience_allEntriesHaveRequiredFields() throws Exception {
        mockMvc.perform(get("/api/experience"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[*].id").exists())
            .andExpect(jsonPath("$[*].company").exists())
            .andExpect(jsonPath("$[*].title").exists())
            .andExpect(jsonPath("$[*].startDate").exists())
            .andExpect(jsonPath("$[*].endDate").exists());
    }

    // --- GET /api/education ---

    @Test
    void getEducation_returns2Entries() throws Exception {
        mockMvc.perform(get("/api/education"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$", hasSize(2)))
            .andExpect(jsonPath("$[0].degree", is("B.S.")))
            .andExpect(jsonPath("$[0].field", is("Information Science")))
            .andExpect(jsonPath("$[0].honors", is("Magna Cum Laude")));
    }

    // --- GET /api/skills ---

    @Test
    void getSkills_noFilter_returnsAll() throws Exception {
        mockMvc.perform(get("/api/skills"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(27))))
            .andExpect(jsonPath("$[0].name").exists())
            .andExpect(jsonPath("$[0].category").exists())
            .andExpect(jsonPath("$[0].proficiency").exists())
            .andExpect(jsonPath("$[0].yearsExperience").exists());
    }

    @Test
    void getSkills_filterByFrontend() throws Exception {
        mockMvc.perform(get("/api/skills").param("category", "frontend"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$", hasSize(greaterThan(0))))
            .andExpect(jsonPath("$[*].category", everyItem(is("frontend"))));
    }

    @Test
    void getSkills_filterByBackend() throws Exception {
        mockMvc.perform(get("/api/skills").param("category", "backend"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$", hasSize(greaterThan(0))))
            .andExpect(jsonPath("$[*].category", everyItem(is("backend"))));
    }

    @Test
    void getSkills_filterByDevops() throws Exception {
        mockMvc.perform(get("/api/skills").param("category", "devops"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$", hasSize(greaterThan(0))))
            .andExpect(jsonPath("$[*].category", everyItem(is("devops"))));
    }

    @Test
    void getSkills_invalidCategory_returns400() throws Exception {
        mockMvc.perform(get("/api/skills").param("category", "invalid"))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.message", containsString("category")));
    }

    // --- GET /api/projects ---

    @Test
    void getProjects_returns3Entries() throws Exception {
        mockMvc.perform(get("/api/projects"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$", hasSize(3)))
            .andExpect(jsonPath("$[0].id").exists())
            .andExpect(jsonPath("$[0].name").exists())
            .andExpect(jsonPath("$[0].description").exists())
            .andExpect(jsonPath("$[0].liveUrl").exists())
            .andExpect(jsonPath("$[0].tags", hasSize(greaterThan(0))));
    }

    // --- GET /api/blog ---

    @Test
    void getBlog_returns5Entries() throws Exception {
        mockMvc.perform(get("/api/blog"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$", hasSize(5)))
            .andExpect(jsonPath("$[0].id").exists())
            .andExpect(jsonPath("$[0].title").exists())
            .andExpect(jsonPath("$[0].date").exists())
            .andExpect(jsonPath("$[0].excerpt").exists())
            .andExpect(jsonPath("$[0].url").exists())
            .andExpect(jsonPath("$[0].tags", hasSize(greaterThan(0))));
    }

    // --- GET /api/resume ---

    @Test
    void getResume_returnsInfo() throws Exception {
        mockMvc.perform(get("/api/resume"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.downloadUrl").exists())
            .andExpect(jsonPath("$.lastUpdated").exists())
            .andExpect(jsonPath("$.format", is("PDF")));
    }

    // --- GET /api/overview ---

    @Test
    void getOverview_containsAllSections() throws Exception {
        mockMvc.perform(get("/api/overview"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.profile.name", is("Danielle Fuglestad")))
            .andExpect(jsonPath("$.experience", hasSize(6)))
            .andExpect(jsonPath("$.education", hasSize(2)))
            .andExpect(jsonPath("$.skills", hasSize(greaterThanOrEqualTo(27))))
            .andExpect(jsonPath("$.projects", hasSize(3)))
            .andExpect(jsonPath("$.blog", hasSize(5)))
            .andExpect(jsonPath("$.resume.format", is("PDF")));
    }

    @Test
    void getOverview_profileMatchesProfileEndpoint() throws Exception {
        mockMvc.perform(get("/api/overview"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.profile.email", is("contactme@daniellefuglestad.dev")))
            .andExpect(jsonPath("$.profile.location", is("Jacksonville, FL")));
    }
}
