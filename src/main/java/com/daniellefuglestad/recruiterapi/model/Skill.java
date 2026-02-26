package com.daniellefuglestad.recruiterapi.model;

public class Skill {

    private String name;
    private String category;
    private int proficiency;
    private int yearsExperience;

    public Skill() {}

    public Skill(String name, String category, int proficiency, int yearsExperience) {
        this.name = name;
        this.category = category;
        this.proficiency = proficiency;
        this.yearsExperience = yearsExperience;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public int getProficiency() { return proficiency; }
    public void setProficiency(int proficiency) { this.proficiency = proficiency; }

    public int getYearsExperience() { return yearsExperience; }
    public void setYearsExperience(int yearsExperience) { this.yearsExperience = yearsExperience; }
}
