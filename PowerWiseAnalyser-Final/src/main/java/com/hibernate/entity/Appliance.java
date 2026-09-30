package com.hibernate.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "appliances")
public class Appliance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "appliance_id")
    private int applianceId;

    @Column(name = "user_id")
    private int userId;

    @Column(name = "appliance_name")
    private String applianceName;

    @Column(name = "quantity")
    private int quantity;

    @Column(name = "power_rating")
    private double powerRating;

    @Column(name = "hours_used_per_day")
    private double hoursUsedPerDay;

    @Column(name = "estimated_units")
    private double estimatedUnits;

    // Default constructor
    public Appliance() {
    }

    // Constructor without ID
    public Appliance(int userId, String applianceName, int quantity,
                     double powerRating, double hoursUsedPerDay,
                     double estimatedUnits) {

        this.userId = userId;
        this.applianceName = applianceName;
        this.quantity = quantity;
        this.powerRating = powerRating;
        this.hoursUsedPerDay = hoursUsedPerDay;
        this.estimatedUnits = estimatedUnits;
    }

    // Constructor with ID
    public Appliance(int applianceId, int userId, String applianceName,
                     int quantity, double powerRating,
                     double hoursUsedPerDay, double estimatedUnits) {

        this.applianceId = applianceId;
        this.userId = userId;
        this.applianceName = applianceName;
        this.quantity = quantity;
        this.powerRating = powerRating;
        this.hoursUsedPerDay = hoursUsedPerDay;
        this.estimatedUnits = estimatedUnits;
    }

    public int getApplianceId() {
        return applianceId;
    }

    public void setApplianceId(int applianceId) {
        this.applianceId = applianceId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getApplianceName() {
        return applianceName;
    }

    public void setApplianceName(String applianceName) {
        this.applianceName = applianceName;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPowerRating() {
        return powerRating;
    }

    public void setPowerRating(double powerRating) {
        this.powerRating = powerRating;
    }

    public double getHoursUsedPerDay() {
        return hoursUsedPerDay;
    }

    public void setHoursUsedPerDay(double hoursUsedPerDay) {
        this.hoursUsedPerDay = hoursUsedPerDay;
    }

    public double getEstimatedUnits() {
        return estimatedUnits;
    }

    public void setEstimatedUnits(double estimatedUnits) {
        this.estimatedUnits = estimatedUnits;
    }
}