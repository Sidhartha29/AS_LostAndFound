package com.example.lostandfound.models;

import com.google.firebase.firestore.IgnoreExtraProperties;

import java.util.Date;

@IgnoreExtraProperties
public class Item {
    private String id;
    private String name;
    private String description;
    private String location;
    private String type; // LOST or FOUND
    private String category; // ID Card, Book, etc.
    private String day;
    private Date date;
    private String contactDetails;
    private String imageUrl;
    private String reporterId;
    private String reporterName;
    private boolean claimed;

    public Item() {
        // Public constructor needed for Firestore
    }

    public Item(String name, String description, String location, String type, String category, 
                String day, Date date, String contactDetails, String imageUrl, String reporterId, String reporterName) {
        this.name = name;
        this.description = description;
        this.location = location;
        this.type = type;
        this.category = category;
        this.day = day;
        this.date = date;
        this.contactDetails = contactDetails;
        this.imageUrl = imageUrl;
        this.reporterId = reporterId;
        this.reporterName = reporterName;
        this.claimed = false;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getDay() { return day; }
    public void setDay(String day) { this.day = day; }

    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }

    public String getContactDetails() { return contactDetails; }
    public void setContactDetails(String contactDetails) { this.contactDetails = contactDetails; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public String getReporterId() { return reporterId; }
    public void setReporterId(String reporterId) { this.reporterId = reporterId; }

    public String getReporterName() { return reporterName; }
    public void setReporterName(String reporterName) { this.reporterName = reporterName; }

    public boolean isClaimed() { return claimed; }
    public void setClaimed(boolean claimed) { this.claimed = claimed; }
}
