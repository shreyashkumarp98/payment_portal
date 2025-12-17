package com.example.Demo_Payment_Service.model;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Date;

@Getter
@Setter
@Entity
@Table(name = "payments")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    @Getter
    @Column(nullable = false, unique = true)
    private String reference;

    @Setter
    @Getter
    @Column(nullable = false)
    private Double amount;


    @Setter
    @Getter
    @Column(nullable = false)
    private String currency;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate(){
        this.createdAt = LocalDateTime.now();
    }


    @Column(nullable = false, unique = true, updatable = false)
    private String clientRequestId;


    public Payment() {}

    public Payment(String reference, Double amount, String currency) {
        this.reference = reference;
        this.amount = amount;
        this.currency = currency;
    }

}
