package com.example.event.model;

import com.example.event.Enums.EventIntent;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "event")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "event_id", unique = true, length = 50)
    private String eventId;

    @Column(length = 50)
    private EventIntent intent;

    @Column(name = "merchant_id", length = 50)
    private String merchantId;

    @Column(name = "merchant_code", length = 50)
    private String merchantCode;

    @Column(length = 50)
    private String acquirer;

    @Column(precision = 18, scale = 2)
    private Long amount;

    @Column(length = 10)
    private String currency;

    @Column(name = "payment_mode", length = 30)
    private String paymentMode;

    // JSONB column
    @Column(name = "payload_json", columnDefinition = "jsonb")
    private String payloadJson;

    @Column(name = "matched_rule_ids")
    private String matchedRuleIds;

    @Column(name = "created_at")
    private LocalDateTime createdAt;


}
