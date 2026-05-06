package com.example.planapp;

import java.io.Serializable;

// Repræsenterer en begivenhed i foreningen
// Implementerer Serializable så objektet kan sendes via Intent.putExtra()
public class Event implements Serializable {

    private String name;
    private String date;
    private String shortDescription;
    private String fullDescription;
    private String url;

    public Event(String name, String date, String shortDescription, String fullDescription, String url) {
        this.name = name;
        this.date = date;
        this.shortDescription = shortDescription;
        this.fullDescription = fullDescription;
        this.url = url;
    }

    public String getName() { return name; }
    public String getDate() { return date; }
    public String getShortDescription() { return shortDescription; }
    public String getFullDescription() { return fullDescription; }
    public String getUrl() { return url; }
}
