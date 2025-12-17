package com.example.Demo_Payment_Service.service;

import com.example.Demo_Payment_Service.model.Payment;
import com.example.Demo_Payment_Service.repository.PaymentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final PaymentReferenceGenerator paymentReferenceGenerator;

    public PaymentService(PaymentRepository paymentRepository, PaymentReferenceGenerator paymentReferenceGenerator) {
        this.paymentRepository = paymentRepository;
        this.paymentReferenceGenerator = paymentReferenceGenerator;
    }


    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }


    @Transactional
    public Payment createPayment(Payment payment){
        if (payment.getAmount() <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
        Optional<Payment> existing = paymentRepository.findByClientRequestId(payment.getClientRequestId());

        if (existing.isPresent()){
            return existing.get();
        }

        payment.setReference(paymentReferenceGenerator.generateReference());
        return paymentRepository.save(payment);
    }


    public Payment getPaymentByReference(String reference){
        return paymentRepository.findByReference(reference).orElseThrow(() -> new RuntimeException("Payment not Found"));
    }

    public Payment updatePayment(String reference, Payment newPaymentData) {

        if (newPaymentData.getAmount() <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
        Payment existing = getPaymentByReference(reference);
        existing.setAmount(newPaymentData.getAmount());
        existing.setCurrency(newPaymentData.getCurrency());
        existing.setReference(reference);
        return paymentRepository.save(existing);
    }

    public void deletePayment(String reference) {
        Payment existing = getPaymentByReference(reference);
        paymentRepository.delete(existing);
    }

}
