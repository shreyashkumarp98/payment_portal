package com.example.Demo_Payment_Service.repository;

import com.example.Demo_Payment_Service.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    Optional<Payment> findByReference(String reference);

    Optional<Payment> findByClientRequestId(String clientReqId);

    @Query("SELECT COUNT(p) FROM Payment p WHERE p.createdAt >= :startOfDay AND p.createdAt < :endOfDay")
    long countPaymentsForDay(@Param("startOfDay") LocalDateTime startOfDay, @Param("endOfDay") LocalDateTime endOfDay
    );

}
