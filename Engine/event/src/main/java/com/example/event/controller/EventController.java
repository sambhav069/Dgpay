package com.example.event.controller;

import com.example.event.Enums.EventIntent;
import com.example.event.dto.EventRequest;
import com.example.event.dto.EventResponse;
import com.example.event.model.event;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/events")
public class EventController {

    @PostMapping("/rule")
    public ResponseEntity<EventResponse> processEventInit(
            @RequestHeader("x-merchant-id") String merchantId,
            @RequestHeader(value = "x-request-id", required = false) String requestId,
            @Valid @RequestBody EventRequest request
    ) {

        // validate header vs payload
        if (!merchantId.equals(request.getMerchantId())) {
            throw new IllegalArgumentException("Merchant mismatch");
        }
        EventIntent intent = EventIntent.valueOf(request.getIntent());

        if (intent == EventIntent.ACQUIRER
                || intent == EventIntent.REFUND
                || intent == EventIntent.CALCULATE) {

            event eventModel= event.builder()
                    .eventId(request.getEventId())
                    .intent(EventIntent.valueOf(request.getIntent()))
                    .merchantId(request.getMerchantId())
                    .merchantCode(request.getMerchantCode())
                    .amount(request.getAmount())
                    .currency(request.getCurrency()).
                    paymentMode(request.getPaymentMode())
                    .payloadJson(request.getPayloadJson()).
                    build();

        }





        return null;
    }
}

