package com.hibernate.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.hibernate.entity.Meter;
import com.hibernate.repo.PowerWiseREPO;

@RestController
@RequestMapping("/api/meters")
public class MeterController {

    private final PowerWiseREPO repo = new PowerWiseREPO();

    // CREATE
    @PostMapping
    public String createMeter(@RequestBody Meter meter) {

        repo.saveMeter(meter);

        return "Meter added successfully";
    }


    // READ ALL
    @GetMapping
    public List<Meter> getAllMeters() {

        return repo.getAllMeters();
    }


    // READ BY ID
    @GetMapping("/{id}")
    public Meter getMeterById(@PathVariable int id) {

        return repo.getMeterById(id);
    }


    // UPDATE
    @PutMapping("/{id}")
    public String updateMeter(
            @PathVariable int id,
            @RequestBody Meter meter) {

        meter.setMeterId(id);

        repo.updateMeter(meter);

        return "Meter updated successfully";
    }


    // DELETE
    @DeleteMapping("/{id}")
    public String deleteMeter(@PathVariable int id) {

        repo.deleteMeter(id);

        return "Meter deleted successfully";
    }
}