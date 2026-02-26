package com.daniellefuglestad.recruiterapi.model;

import java.util.List;

public class Experience {

    private String id;
    private String company;
    private String title;
    private String startDate;
    private String endDate;
    private String location;
    private List<String> bullets;

    public Experience() {}

    public Experience(String id, String company, String title, String startDate, String endDate,
                      String location, List<String> bullets) {
        this.id = id;
        this.company = company;
        this.title = title;
        this.startDate = startDate;
        this.endDate = endDate;
        this.location = location;
        this.bullets = bullets;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getStartDate() { return startDate; }
    public void setStartDate(String startDate) { this.startDate = startDate; }

    public String getEndDate() { return endDate; }
    public void setEndDate(String endDate) { this.endDate = endDate; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public List<String> getBullets() { return bullets; }
    public void setBullets(List<String> bullets) { this.bullets = bullets; }
}
