package com.hibernate.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.hibernate.entity.Billing;
import com.hibernate.repo.PowerWiseREPO;

@RestController
@RequestMapping("/api/billing")
public class BillingController {

    private final PowerWiseREPO repo = new PowerWiseREPO();

    // CREATE
    @PostMapping
    public String createBilling(@RequestBody Billing billing) {

        // Calculate energy charge
        double energyCharge =
                billing.getUnitsConsumed()
                        * billing.getRatePerUnit();

        // Calculate total bill amount
        double totalAmount =
                energyCharge
                        + billing.getFixedCharge();

        billing.setTotalAmount(totalAmount);

        // Set default payment status
        if (billing.getPaymentStatus() == null
                || billing.getPaymentStatus().isEmpty()) {

            billing.setPaymentStatus("Pending");
        }

        repo.saveBilling(billing);

        return "Bill generated successfully. Total Amount: ₹"
                + String.format("%.2f", totalAmount);
    }

    // READ - ALL
    @GetMapping
    public List<Billing> getAllBilling() {

        return repo.getAllBillings();
    }

    // READ - BY ID
    @GetMapping("/{id}")
    public Billing getBillingById(
            @PathVariable int id) {

        return repo.getBillingById(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public String updateBilling(
            @PathVariable int id,
            @RequestBody Billing billing) {

        billing.setBillId(id);

        // Recalculate energy charge
        double energyCharge =
                billing.getUnitsConsumed()
                        * billing.getRatePerUnit();

        // Recalculate total amount
        double totalAmount =
                energyCharge
                        + billing.getFixedCharge();

        billing.setTotalAmount(totalAmount);

        repo.updateBilling(billing);

        return "Bill updated successfully. Total Amount: ₹"
                + String.format("%.2f", totalAmount);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteBilling(
            @PathVariable int id) {

        repo.deleteBilling(id);

        return "Bill deleted successfully";
    }
}