package com.example.Demo_Payment_Service.controller;


import com.example.Demo_Payment_Service.model.Payment;
import com.example.Demo_Payment_Service.service.PaymentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/payments")
public class PaymentController {


    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }


    @GetMapping("/getAll")
    public ResponseEntity<List<Payment>> getPayments() {
        List<Payment> payments = paymentService.getAllPayments();
        return ResponseEntity.ok(payments);
    }

    @GetMapping("/get/{reference}")
    public ResponseEntity<Payment> getPaymentById(@PathVariable String reference) {
        Payment payment = paymentService.getPaymentByReference(reference);
        return ResponseEntity.ok(payment);
    }


    @PostMapping("/add")
    public ResponseEntity<Payment> addPayment(@RequestBody Payment payment) {
        Payment savedPayment  = paymentService.createPayment(payment);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedPayment);
    }

    @PutMapping("/update/{reference}")
    public ResponseEntity<Payment> updatePayment(@PathVariable String reference,  @RequestBody Payment payment){
        Payment updatedPayment  =paymentService.updatePayment(reference, payment);
        return ResponseEntity.ok(updatedPayment);
    }


    @DeleteMapping("/delete/{reference}")
    public ResponseEntity<Void> deletePayment(@PathVariable String reference) {
        paymentService.deletePayment(reference);
        return ResponseEntity.noContent().build();
    }

}
