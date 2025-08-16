package com.runtime.model;

public class Job {
    private String jobId; // Unique ID for Firebase
    private String malakId; // ID of the user who posted the job
    private String description;
    private String payment;
    private String duration; // e.g., "3 days", "8 hours"
    private int numberOfKamgars;
    private String status; // e.g., "Active", "Completed", "Canceled"

    // Use primitive long instead of Timestamp
    private String role;
    private long timestamp;

    public Job() {
        // Default constructor for Firebase deserialization
    }

    public Job(String malakId, String description, String duration, int numberOfKamgars) {
        this.malakId = malakId;
        this.description = description;
        this.duration = duration;
        this.numberOfKamgars = numberOfKamgars;
        this.status = "Active"; // Default status
    }

    // Getters and Setters
    public String getJobId() {
        return jobId;
    }

    public void setJobId(String jobId) {
        this.jobId = jobId;
    }

    public String getMalakId() {
        return malakId;
    }

    public void setMalakId(String malakId) {
        this.malakId = malakId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPayment() {
        return payment;
    }

    public void setPayment(String payment2) {
        this.payment = payment2;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public int getNumberOfKamgars() {
        return numberOfKamgars;
    }

    public void setNumberOfKamgars(int numberOfKamgars) {
        this.numberOfKamgars = numberOfKamgars;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Object getPostedBy() {
        return malakId;
    }

    public void setPostedBy(Object object) {
        if (object == null || object instanceof String) {
            this.malakId = (String) object;
        } else {
            throw new IllegalArgumentException("setPostedBy expects a String argument");
        }
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    @Override
    public String toString() {
        return "Job ID: " + jobId +
               ", Description: '" + description + '\'' +
               ", Payment: " + payment +
               ", Duration: '" + duration + '\'' +
               ", Kamgars Needed: " + numberOfKamgars +
               ", Status: " + status;
    }

    // public String getSalary() {
    //     // TODO Auto-generated method stub
    //     throw new UnsupportedOperationException("Unimplemented method 'getSalary'");
    // }

    // public void setSalary(String string) {
    //     // TODO Auto-generated method stub
    //     throw new UnsupportedOperationException("Unimplemented method 'setSalary'");
    // }
}
