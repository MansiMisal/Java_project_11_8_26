package com.hibernate.entity;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "consumption")
public class Consumption {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "consumption_id")
    private int consumptionId;

    @Column(name = "meter_id")
    private int meterId;

    @Column(name = "previous_reading")
    private double previousReading;

    @Column(name = "current_reading")
    private double currentReading;

    @Column(name = "units_consumed")
    private double unitsConsumed;

    @Column(name = "consumption_type")
    private String consumptionType;

    @Column(name = "reading_date")
    private Date readingDate;


    // Default Constructor
    public Consumption() {
    }


    // Constructor without ID
    public Consumption(int meterId,
                       double previousReading,
                       double currentReading,
                       double unitsConsumed,
                       String consumptionType,
                       Date readingDate) {

        this.meterId = meterId;
        this.previousReading = previousReading;
        this.currentReading = currentReading;
        this.unitsConsumed = unitsConsumed;
        this.consumptionType = consumptionType;
        this.readingDate = readingDate;
    }


    // Constructor with ID
    public Consumption(int consumptionId,
                       int meterId,
                       double previousReading,
                       double currentReading,
                       double unitsConsumed,
                       String consumptionType,
                       Date readingDate) {

        this.consumptionId = consumptionId;
        this.meterId = meterId;
        this.previousReading = previousReading;
        this.currentReading = currentReading;
        this.unitsConsumed = unitsConsumed;
        this.consumptionType = consumptionType;
        this.readingDate = readingDate;
    }


    // Get Consumption ID
    public int getConsumptionId() {
        return consumptionId;
    }

    public void setConsumptionId(int consumptionId) {
        this.consumptionId = consumptionId;
    }


    // Get Meter ID
    public int getMeterId() {
        return meterId;
    }

    public void setMeterId(int meterId) {
        this.meterId = meterId;
    }


    // Get Previous Reading
    public double getPreviousReading() {
        return previousReading;
    }

    public void setPreviousReading(double previousReading) {
        this.previousReading = previousReading;
    }


    // Get Current Reading
    public double getCurrentReading() {
        return currentReading;
    }

    public void setCurrentReading(double currentReading) {
        this.currentReading = currentReading;
    }


    // Get Units Consumed
    public double getUnitsConsumed() {
        return unitsConsumed;
    }

    public void setUnitsConsumed(double unitsConsumed) {
        this.unitsConsumed = unitsConsumed;
    }


    // Get Consumption Type
    public String getConsumptionType() {
        return consumptionType;
    }

    public void setConsumptionType(String consumptionType) {
        this.consumptionType = consumptionType;
    }


    // Get Reading Date
    public Date getReadingDate() {
        return readingDate;
    }

    public void setReadingDate(Date readingDate) {
        this.readingDate = readingDate;
    }
}