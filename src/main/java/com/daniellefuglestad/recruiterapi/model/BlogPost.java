package com.daniellefuglestad.recruiterapi.model;

import java.util.List;

public class BlogPost {

    private String id;
    private String title;
    private String date;
    private String excerpt;
    private String url;
    private List<String> tags;

    public BlogPost() {}

    public BlogPost(String id, String title, String date, String excerpt, String url,
                    List<String> tags) {
        this.id = id;
        this.title = title;
        this.date = date;
        this.excerpt = excerpt;
        this.url = url;
        this.tags = tags;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getExcerpt() { return excerpt; }
    public void setExcerpt(String excerpt) { this.excerpt = excerpt; }

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }

    public List<String> getTags() { return tags; }
    public void setTags(List<String> tags) { this.tags = tags; }
}
