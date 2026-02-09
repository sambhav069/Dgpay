package com.example.notificatioon;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderEvent {

    private String orderId;
//    private Long amount ;
    private String message;
    private String customerEmail;
}
