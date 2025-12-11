package com.royalspring.app.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "rental_contracts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RentalContract {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String landlord;

    @Column(nullable = false, length = 200)
    private String tenant;

    @Column(nullable = false, length = 300)
    private String address;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal rent;

    @Column(nullable = false)
    private Integer paymentDay;

    @Column(nullable = false)
    private Integer termMonths;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal deposit;

    @Column(length = 500)
    private String utilities;

    @Column(length = 2000)
    private String clauses;

    @Column(nullable = false)
    private LocalDate contractDate;
}