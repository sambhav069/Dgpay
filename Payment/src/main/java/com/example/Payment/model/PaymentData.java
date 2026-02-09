package com.example.Payment.model;

import com.example.Payment.dto.MerchantDetail;
import com.example.Payment.enums.PaymentMethod;
import com.example.Payment.enums.PaymentStatus;
import com.fasterxml.jackson.databind.JsonNode;
import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.processing.SQL;
import org.hibernate.type.SqlTypes;

import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "payment_data")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // nullable by default
    @Column(unique = true)
    private String orderId;

    private String customerEmail;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "merchant_snapshot", columnDefinition = "jsonb")
    private JsonNode merchantSnapshot;


    private Long amount;

    @Enumerated(EnumType.STRING)
    private PaymentMethod paymentMethod;

    @Enumerated(EnumType.STRING)
    private PaymentStatus status;

    @Column(name = "payment_reference_id", unique = true)
    private String paymentReferenceId;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "payment_instruments_data", columnDefinition = "jsonb")
    private JsonNode PaymentInstrumentsData;

    @CreationTimestamp
    private LocalDateTime createdAt;
}
