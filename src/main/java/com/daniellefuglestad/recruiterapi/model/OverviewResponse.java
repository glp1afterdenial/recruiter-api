package com.daniellefuglestad.recruiterapi.model;

import java.util.List;

public class OverviewResponse {

    private Profile profile;
    private List<Experience> experience;
    private List<Education> education;
    private List<Skill> skills;
    private List<Project> projects;
    private List<BlogPost> blog;
    private ResumeInfo resume;

    public OverviewResponse() {}

    public OverviewResponse(Profile profile, List<Experience> experience, List<Education> education,
                            List<Skill> skills, List<Project> projects, List<BlogPost> blog,
                            ResumeInfo resume) {
        this.profile = profile;
        this.experience = experience;
        this.education = education;
        this.skills = skills;
        this.projects = projects;
        this.blog = blog;
        this.resume = resume;
    }

    public Profile getProfile() { return profile; }
    public void setProfile(Profile profile) { this.profile = profile; }

    public List<Experience> getExperience() { return experience; }
    public void setExperience(List<Experience> experience) { this.experience = experience; }

    public List<Education> getEducation() { return education; }
    public void setEducation(List<Education> education) { this.education = education; }

    public List<Skill> getSkills() { return skills; }
    public void setSkills(List<Skill> skills) { this.skills = skills; }

    public List<Project> getProjects() { return projects; }
    public void setProjects(List<Project> projects) { this.projects = projects; }

    public List<BlogPost> getBlog() { return blog; }
    public void setBlog(List<BlogPost> blog) { this.blog = blog; }

    public ResumeInfo getResume() { return resume; }
    public void setResume(ResumeInfo resume) { this.resume = resume; }
}
