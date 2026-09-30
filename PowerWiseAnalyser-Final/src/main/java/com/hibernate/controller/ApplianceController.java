package com.hibernate.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.hibernate.entity.Appliance;
import com.hibernate.repo.PowerWiseREPO;

@RestController
@RequestMapping("/api/appliances")
public class ApplianceController {

    private final PowerWiseREPO repo = new PowerWiseREPO();

    // CREATE
    @PostMapping
    public String createAppliance(@RequestBody Appliance appliance) {
        repo.saveAppliance(appliance);
        return "Appliance added successfully";
    }

    // READ ALL
    @GetMapping
    public List<Appliance> getAllAppliances() {
        return repo.getAllAppliances();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public Appliance getApplianceById(@PathVariable int id) {
        return repo.getApplianceById(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public String updateAppliance(
            @PathVariable int id,
            @RequestBody Appliance appliance) {

        appliance.setApplianceId(id);
        repo.updateAppliance(appliance);

        return "Appliance updated successfully";
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteAppliance(@PathVariable int id) {
        repo.deleteAppliance(id);
        return "Appliance deleted successfully";
    }
}