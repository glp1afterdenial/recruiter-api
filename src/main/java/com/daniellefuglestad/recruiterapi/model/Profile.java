package com.daniellefuglestad.recruiterapi.model;

public class Profile {

    private String name;
    private String title;
    private String location;
    private String email;
    private String phone;
    private String bio;
    private String linkedInUrl;
    private String githubUrl;
    private String portfolioUrl;

    public Profile() {}

    public Profile(String name, String title, String location, String email, String phone,
                   String bio, String linkedInUrl, String githubUrl, String portfolioUrl) {
        this.name = name;
        this.title = title;
        this.location = location;
        this.email = email;
        this.phone = phone;
        this.bio = bio;
        this.linkedInUrl = linkedInUrl;
        this.githubUrl = githubUrl;
        this.portfolioUrl = portfolioUrl;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }

    public String getLinkedInUrl() { return linkedInUrl; }
    public void setLinkedInUrl(String linkedInUrl) { this.linkedInUrl = linkedInUrl; }

    public String getGithubUrl() { return githubUrl; }
    public void setGithubUrl(String githubUrl) { this.githubUrl = githubUrl; }

    public String getPortfolioUrl() { return portfolioUrl; }
    public void setPortfolioUrl(String portfolioUrl) { this.portfolioUrl = portfolioUrl; }
}
