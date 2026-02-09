package com.example.event.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EventRequest {

    private String eventId;
    private String intent;
    private String merchantId;
    private String merchantCode;
    private Long amount;
    private String currency;
    private String paymentMode;
    private String payloadJson;
}
