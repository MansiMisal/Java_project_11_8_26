package com.hibernate.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.hibernate.entity.Consumption;
import com.hibernate.repo.PowerWiseREPO;

@RestController
@RequestMapping("/api/consumptions")
public class ConsumptionController {

    private final PowerWiseREPO repo = new PowerWiseREPO();

    // CREATE
    @PostMapping
    public String createConsumption(
            @RequestBody Consumption consumption) {

        // Calculate consumed units automatically
        double units =
                consumption.getCurrentReading()
                        - consumption.getPreviousReading();

        consumption.setUnitsConsumed(units);

        repo.saveConsumption(consumption);

        return "Consumption added successfully";
    }


    // READ ALL
    @GetMapping
    public List<Consumption> getAllConsumptions() {

        return repo.getAllConsumptions();
    }


    // READ BY ID
    @GetMapping("/{id}")
    public Consumption getConsumptionById(
            @PathVariable int id) {

        return repo.getConsumptionById(id);
    }


    // UPDATE
    @PutMapping("/{id}")
    public String updateConsumption(
            @PathVariable int id,
            @RequestBody Consumption consumption) {

        consumption.setConsumptionId(id);

        // Recalculate units during update
        double units =
                consumption.getCurrentReading()
                        - consumption.getPreviousReading();

        consumption.setUnitsConsumed(units);

        repo.updateConsumption(consumption);

        return "Consumption updated successfully";
    }


    // DELETE
    @DeleteMapping("/{id}")
    public String deleteConsumption(
            @PathVariable int id) {

        repo.deleteConsumption(id);

        return "Consumption deleted successfully";
    }
}