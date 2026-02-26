package com.daniellefuglestad.recruiterapi.model;

public class Education {

    private String id;
    private String institution;
    private String degree;
    private String field;
    private String graduationDate;
    private String honors;

    public Education() {}

    public Education(String id, String institution, String degree, String field,
                     String graduationDate, String honors) {
        this.id = id;
        this.institution = institution;
        this.degree = degree;
        this.field = field;
        this.graduationDate = graduationDate;
        this.honors = honors;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getInstitution() { return institution; }
    public void setInstitution(String institution) { this.institution = institution; }

    public String getDegree() { return degree; }
    public void setDegree(String degree) { this.degree = degree; }

    public String getField() { return field; }
    public void setField(String field) { this.field = field; }

    public String getGraduationDate() { return graduationDate; }
    public void setGraduationDate(String graduationDate) { this.graduationDate = graduationDate; }

    public String getHonors() { return honors; }
    public void setHonors(String honors) { this.honors = honors; }
}
