package com.example.Payment.controller.response;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderResponse {

    private String PaymentRefrenceId;
    private String errorMessage;
}
