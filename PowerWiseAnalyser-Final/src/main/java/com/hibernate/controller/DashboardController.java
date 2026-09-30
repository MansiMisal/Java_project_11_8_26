package com.hibernate.controller;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hibernate.entity.Alert;
import com.hibernate.entity.Appliance;
import com.hibernate.entity.Billing;
import com.hibernate.entity.Consumption;
import com.hibernate.entity.Meter;
import com.hibernate.repo.PowerWiseREPO;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final PowerWiseREPO repo = new PowerWiseREPO();

    @GetMapping("/{userId}")
    public Map<String, Object> getDashboardData(
            @PathVariable int userId) {

        Map<String, Object> dashboard = new HashMap<>();

        List<Meter> meters = repo.getAllMeters();
        List<Appliance> appliances = repo.getAllAppliances();
        List<Consumption> consumptions = repo.getAllConsumptions();
        List<Billing> bills = repo.getAllBillings();
        List<Alert> alerts = repo.getAllAlerts();

        // Find all meters belonging to the logged-in user
        Set<Integer> userMeterIds = new HashSet<>();

        if (meters != null) {
            for (Meter meter : meters) {

                if (meter.getUserId() == userId) {
                    userMeterIds.add(meter.getMeterId());
                }
            }
        }

        // Calculate total consumption
        double totalConsumption = 0;

        if (consumptions != null) {

            for (Consumption consumption : consumptions) {

                if (userMeterIds.contains(
                        consumption.getMeterId())) {

                    totalConsumption +=
                            consumption.getUnitsConsumed();
                }
            }
        }

        // Count user's appliances
        int totalAppliances = 0;

        if (appliances != null) {

            for (Appliance appliance : appliances) {

                if (appliance.getUserId() == userId) {
                    totalAppliances++;
                }
            }
        }

        // Get latest bill
        double currentBill = 0;
        int latestBillId = 0;

        if (bills != null) {

            for (Billing bill : bills) {

                if (userMeterIds.contains(
                        bill.getMeterId())) {

                    if (bill.getBillId() > latestBillId) {

                        latestBillId =
                                bill.getBillId();

                        currentBill =
                                bill.getTotalAmount();
                    }
                }
            }
        }

        // Count user's alerts
        int totalAlerts = 0;

        if (alerts != null) {

            for (Alert alert : alerts) {

                if (alert.getUserId() == userId) {
                    totalAlerts++;
                }
            }
        }

        // Send values to frontend
        dashboard.put(
                "totalConsumption",
                totalConsumption
        );

        dashboard.put(
                "totalAppliances",
                totalAppliances
        );

        dashboard.put(
                "currentBill",
                currentBill
        );

        dashboard.put(
                "totalAlerts",
                totalAlerts
        );

        return dashboard;
    }
}