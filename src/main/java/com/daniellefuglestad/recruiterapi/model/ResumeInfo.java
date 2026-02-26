package com.daniellefuglestad.recruiterapi.model;

public class ResumeInfo {

    private String downloadUrl;
    private String lastUpdated;
    private String format;

    public ResumeInfo() {}

    public ResumeInfo(String downloadUrl, String lastUpdated, String format) {
        this.downloadUrl = downloadUrl;
        this.lastUpdated = lastUpdated;
        this.format = format;
    }

    public String getDownloadUrl() { return downloadUrl; }
    public void setDownloadUrl(String downloadUrl) { this.downloadUrl = downloadUrl; }

    public String getLastUpdated() { return lastUpdated; }
    public void setLastUpdated(String lastUpdated) { this.lastUpdated = lastUpdated; }

    public String getFormat() { return format; }
    public void setFormat(String format) { this.format = format; }
}
