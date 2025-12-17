package com.example.Demo_Payment_Service.service;

import com.example.Demo_Payment_Service.repository.PaymentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class PaymentReferenceGenerator {
    private final PaymentRepository paymentRepository;

    public PaymentReferenceGenerator(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    @Transactional
    public String generateReference() {
        LocalDate today = LocalDate.now();

        LocalDateTime startOfDay = today.atStartOfDay();
        LocalDateTime endOfDay = today.plusDays(1).atStartOfDay();

        long count = paymentRepository.countPaymentsForDay(startOfDay, endOfDay);

        long sequence = count + 1;

        return String.format(
                "PAY-%s-%04d",
                today.format(DateTimeFormatter.BASIC_ISO_DATE),
                sequence
        );
    }
}
