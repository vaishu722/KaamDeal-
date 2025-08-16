package com.runtime.model;

public class Application {
    private String applicationId; // Unique ID for Firebase
    private String jobId;
    private String kamgarId; // ID of the user who applied
    private String kamgarName; // Name of the applicant
    private String status; // e.g., "Pending", "Accepted", "Rejected"
    private String name;
    private String mobile;
    private int age;
    private String gender;
    private String workType;
    private double paymentExpected;


    public Application() {
        // Default constructor for Firebase deserialization
    }

    public Application(String jobId, String kamgarId, String kamgarName, String name, String mobile, int age, String gender, String workType, double paymentExpected) {
        this.jobId = jobId;
        this.kamgarId = kamgarId;
        this.kamgarName = kamgarName;
        this.name = name;
        this.mobile = mobile;
        this.age = age;
        this.gender = gender;
        this.workType = workType;
        this.paymentExpected = paymentExpected;
        this.status = "Pending"; // Default status
    }

    // Getters and Setters
    public String getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(String applicationId) {
        this.applicationId = applicationId;
    }

    public String getJobId() {
        return jobId;
    }

    public void setJobId(String jobId) {
        this.jobId = jobId;
    }

    public String getKamgarId() {
        return kamgarId;
    }

    public void setKamgarId(String kamgarId) {
        this.kamgarId = kamgarId;
    }

    public String getKamgarName() {
        return kamgarName;
    }

    public void setKamgarName(String kamgarName) {
        this.kamgarName = kamgarName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getWorkType() {
        return workType;
    }

    public void setWorkType(String workType) {
        this.workType = workType;
    }

    public double getPaymentExpected() {
        return paymentExpected;
    }

    public void setPaymentExpected(double paymentExpected) {
        this.paymentExpected = paymentExpected;
    }

    @Override
    public String toString() {
        return "Application ID: " + applicationId +
               ", Job ID: " + jobId +
               ", Kamgar ID: " + kamgarId +
               ", Kamgar Name: '" + kamgarName + '\'' +
               ", Status: '" + status + '\'' +
               ", Name: '" + name + '\'' +
               ", Mobile: '" + mobile + '\'' +
               ", Age: " + age +
               ", Gender: '" + gender + '\'' +
               ", Work Type: '" + workType + '\'' +
               ", Payment Expected: " + paymentExpected;
    }
}