package PawRescue.model;

import java.util.Date;

public class Case {

    private int caseId;
    private int reporterUserId;
    private String description;
    private String locationDetails;
    private String imagePath;
    private Date reportDate;
    private String status;
    private int assignedPartnerId;
    private String latitude;
    private String longitude;

    // Constructor for new case
    public Case(int reporterUserId, String description,
                String locationDetails, String imagePath,
                String latitude, String longitude) {

        this.reporterUserId = reporterUserId;
        this.description = description;
        this.locationDetails = locationDetails;
        this.imagePath = imagePath;
        this.latitude = latitude;
        this.longitude = longitude;
        this.status = "PENDING";
    }

    // Full constructor
    public Case(int caseId, int reporterUserId, String description,
                String locationDetails, String imagePath,
                Date reportDate, String status,
                int assignedPartnerId,
                String latitude, String longitude) {

        this.caseId = caseId;
        this.reporterUserId = reporterUserId;
        this.description = description;
        this.locationDetails = locationDetails;
        this.imagePath = imagePath;
        this.reportDate = reportDate;
        this.status = status;
        this.assignedPartnerId = assignedPartnerId;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    // Getters

    public int getCaseId() {
        return caseId;
    }

    public int getReporterUserId() {
        return reporterUserId;
    }

    public String getDescription() {
        return description;
    }

    public String getLocationDetails() {
        return locationDetails;
    }

    // Alias method (dashboard ke liye)
    public String getLocation() {
        return locationDetails;
    }

    public String getImagePath() {
        return imagePath;
    }

    public Date getReportDate() {
        return reportDate;
    }

    public String getStatus() {
        return status;
    }

    public int getAssignedPartnerId() {
        return assignedPartnerId;
    }

    public String getLatitude() {
        return latitude;
    }

    public String getLongitude() {
        return longitude;
    }

    // Setter for status
    public void setStatus(String status) {
        this.status = status;
    }
}