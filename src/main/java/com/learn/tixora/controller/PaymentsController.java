package com.learn.tixora.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.learn.tixora.dtos.PaymentsDto;
import com.learn.tixora.services.PaymentsService;

@RestController
@RequestMapping("/payments")
@CrossOrigin
public class PaymentsController {

    @Autowired
    private PaymentsService paymentsService;

    @PostMapping
    public ResponseEntity<PaymentsDto> addPayment(@RequestBody PaymentsDto paymentsDto) {

        PaymentsDto savedPayment = paymentsService.addPayment(paymentsDto);
        return new ResponseEntity<>(savedPayment, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PaymentsDto> getPaymentById(@PathVariable Integer id) {

        return ResponseEntity.ok(paymentsService.getPaymentById(id));
    }

    @GetMapping
    public ResponseEntity<List<PaymentsDto>> getAllPayments() {

        return ResponseEntity.ok(paymentsService.getAllPayments());
    }

    @PutMapping("/{id}")
    public ResponseEntity<PaymentsDto> updatePayment(
            @RequestBody PaymentsDto paymentsDto,
            @PathVariable Integer id) {

        return ResponseEntity.ok(paymentsService.updatePayment(paymentsDto, id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deletePayment(@PathVariable Integer id) {

        paymentsService.deletePayment(id);

        Map<String, String> response = new HashMap<>();
        response.put("message", "Payment deleted successfully");
        response.put("status", "success");

        return ResponseEntity.ok(response);
    }
}