package com.hibernate.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.hibernate.entity.Appliance;
import com.hibernate.entity.Billing;
import com.hibernate.entity.EnergySuggestion;
import com.hibernate.entity.Meter;
import com.hibernate.repo.PowerWiseREPO;

@RestController
@RequestMapping("/api/suggestions")
public class EnergySuggestionController {

    private final PowerWiseREPO repo = new PowerWiseREPO();

    // CREATE
    @PostMapping
    public String createSuggestion(@RequestBody EnergySuggestion suggestion) {
        repo.saveEnergySuggestion(suggestion);
        return "Energy suggestion added successfully";
    }

    // READ - ALL
    @GetMapping
    public List<EnergySuggestion> getAllSuggestions() {
        return repo.getAllEnergySuggestions();
    }

    // READ - BY ID
    @GetMapping("/{id}")
    public EnergySuggestion getSuggestionById(@PathVariable int id) {
        return repo.getEnergySuggestionById(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public String updateSuggestion(
            @PathVariable int id,
            @RequestBody EnergySuggestion suggestion) {

        suggestion.setSuggestionId(id);
        repo.updateEnergySuggestion(suggestion);

        return "Energy suggestion updated successfully";
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteSuggestion(@PathVariable int id) {
        repo.deleteEnergySuggestion(id);
        return "Energy suggestion deleted successfully";
    }

    // GENERATE PERSONALIZED SUGGESTIONS
    @GetMapping("/generate/{userId}")
    public List<EnergySuggestion> generateSuggestions(
            @PathVariable int userId) {

        List<EnergySuggestion> suggestions = new ArrayList<>();

        // Get all appliances
        List<Appliance> appliances = repo.getAllAppliances();

        // Get all meters
        List<Meter> meters = repo.getAllMeters();

        // Get all bills
        List<Billing> bills = repo.getAllBillings();

        double userBill = 0;

        /*
         * Find the meter of the current user.
         * Then find the billing record connected
         * with that meter.
         */
        if (meters != null && bills != null) {

            for (Meter meter : meters) {

                if (meter.getUserId() != userId) {
                    continue;
                }

                int meterId = meter.getMeterId();

                for (Billing bill : bills) {

                    if (bill.getMeterId() == meterId) {
                        userBill = bill.getTotalAmount();
                    }
                }
            }
        }

        /*
         * BILL BASED PERSONALIZED SUGGESTION
         *
         * This suggestion will be generated
         * when the bill is ₹400 or more.
         */
        if (userBill >= 400) {

            EnergySuggestion suggestion = new EnergySuggestion();

            suggestion.setUserId(userId);

            suggestion.setTitle(
                    "Reduce Your Electricity Bill"
            );

            suggestion.setCategory(
                    "Bill Analysis"
            );

            suggestion.setDescription(
                    "Your current electricity bill is approximately ₹"
                            + String.format("%.2f", userBill)
                            + "."
            );

            suggestion.setRecommendedAction(
                    "Monitor high-energy appliances such as AC, "
                            + "heater and other high-power devices. "
                            + "Reducing their daily usage can help lower "
                            + "your next electricity bill."
            );

            // Estimate 10% possible saving
            suggestion.setEstimatedSaving(
                    userBill * 0.10
            );

            suggestions.add(suggestion);
        }

        /*
         * HIGH BILL SUGGESTION
         *
         * This additional suggestion will appear
         * when the bill is ₹1000 or more.
         */
        if (userBill >= 1000) {

            EnergySuggestion suggestion = new EnergySuggestion();

            suggestion.setUserId(userId);

            suggestion.setTitle(
                    "High Electricity Bill"
            );

            suggestion.setCategory(
                    "Bill Reduction"
            );

            suggestion.setDescription(
                    "Your electricity bill is ₹"
                            + String.format("%.2f", userBill)
                            + ", which indicates higher monthly "
                            + "energy usage."
            );

            suggestion.setRecommendedAction(
                    "Reduce the usage time of high-power appliances "
                            + "and switch off appliances when they are "
                            + "not required."
            );

            // Estimate 15% possible saving
            suggestion.setEstimatedSaving(
                    userBill * 0.15
            );

            suggestions.add(suggestion);
        }

        /*
         * If the user has no appliances,
         * return the bill-based suggestions.
         */
        if (appliances == null || appliances.isEmpty()) {
            return suggestions;
        }

        /*
         * APPLIANCE BASED PERSONALIZED SUGGESTIONS
         */
        for (Appliance appliance : appliances) {

            // Process only appliances belonging to this user
            if (appliance.getUserId() != userId) {
                continue;
            }

            double dailyUnits = appliance.getEstimatedUnits();

            String applianceName =
                    appliance.getApplianceName();

            double hours =
                    appliance.getHoursUsedPerDay();

            double power =
                    appliance.getPowerRating();

            /*
             * HIGH CONSUMPTION APPLIANCE
             */
            if (dailyUnits >= 5) {

                double estimatedSaving =
                        dailyUnits * 30 * 0.20;

                EnergySuggestion suggestion =
                        new EnergySuggestion();

                suggestion.setUserId(userId);

                suggestion.setTitle(
                        "Reduce " + applianceName + " Usage"
                );

                suggestion.setCategory(
                        "High Consumption"
                );

                suggestion.setDescription(
                        applianceName
                                + " is consuming approximately "
                                + String.format("%.2f", dailyUnits)
                                + " units per day."
                );

                suggestion.setRecommendedAction(
                        "Try reducing usage from "
                                + String.format("%.1f", hours)
                                + " hours per day. Current power rating is "
                                + String.format("%.0f", power)
                                + " W."
                );

                suggestion.setEstimatedSaving(
                        estimatedSaving
                );

                suggestions.add(suggestion);
            }

            /*
             * HIGH USAGE TIME
             */
            if (hours >= 6) {

                double estimatedSaving =
                        dailyUnits * 30 * 0.15;

                EnergySuggestion suggestion =
                        new EnergySuggestion();

                suggestion.setUserId(userId);

                suggestion.setTitle(
                        "Reduce Daily Usage Time"
                );

                suggestion.setCategory(
                        "Usage Time"
                );

                suggestion.setDescription(
                        applianceName
                                + " is being used for about "
                                + String.format("%.1f", hours)
                                + " hours per day."
                );

                suggestion.setRecommendedAction(
                        "Try reducing daily usage by 1 to 2 hours "
                                + "when possible."
                );

                suggestion.setEstimatedSaving(
                        estimatedSaving
                );

                suggestions.add(suggestion);
            }

            /*
             * HIGH POWER APPLIANCE
             */
            if (power >= 1000) {

                EnergySuggestion suggestion =
                        new EnergySuggestion();

                suggestion.setUserId(userId);

                suggestion.setTitle(
                        "High Power Appliance"
                );

                suggestion.setCategory(
                        "Energy Efficiency"
                );

                suggestion.setDescription(
                        applianceName
                                + " has a high power rating of "
                                + String.format("%.0f", power)
                                + " W."
                );

                suggestion.setRecommendedAction(
                        "Use this appliance only when required "
                                + "and consider an energy-efficient model "
                                + "when replacing it."
                );

                suggestion.setEstimatedSaving(
                        dailyUnits * 30 * 0.10
                );

                suggestions.add(suggestion);
            }
        }

        return suggestions;
    }
}