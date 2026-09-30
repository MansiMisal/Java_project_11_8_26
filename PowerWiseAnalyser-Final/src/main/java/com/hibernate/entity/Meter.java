package com.hibernate.entity;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "meters")
public class Meter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "meter_id")
    private int meterId;

    @Column(name = "user_id")
    private int userId;

    @Column(name = "meter_number")
    private String meterNumber;

    @Column(name = "meter_type")
    private String meterType;

    @Column(name = "installation_date")
    private Date installationDate;

    @Column(name = "current_reading")
    private double currentReading;

    public Meter() {
    }

    public Meter(int userId, String meterNumber, String meterType,
                 Date installationDate, double currentReading) {
        this.userId = userId;
        this.meterNumber = meterNumber;
        this.meterType = meterType;
        this.installationDate = installationDate;
        this.currentReading = currentReading;
    }

    public Meter(int meterId, int userId, String meterNumber,
                 String meterType, Date installationDate,
                 double currentReading) {
        this.meterId = meterId;
        this.userId = userId;
        this.meterNumber = meterNumber;
        this.meterType = meterType;
        this.installationDate = installationDate;
        this.currentReading = currentReading;
    }

    public int getMeterId() {
        return meterId;
    }

    public void setMeterId(int meterId) {
        this.meterId = meterId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getMeterNumber() {
        return meterNumber;
    }

    public void setMeterNumber(String meterNumber) {
        this.meterNumber = meterNumber;
    }

    public String getMeterType() {
        return meterType;
    }

    public void setMeterType(String meterType) {
        this.meterType = meterType;
    }

    public Date getInstallationDate() {
        return installationDate;
    }

    public void setInstallationDate(Date installationDate) {
        this.installationDate = installationDate;
    }

    public double getCurrentReading() {
        return currentReading;
    }

    public void setCurrentReading(double currentReading) {
        this.currentReading = currentReading;
    }
}