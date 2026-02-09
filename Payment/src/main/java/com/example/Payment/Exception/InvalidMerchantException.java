package com.example.Payment.Exception;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;


public class InvalidMerchantException extends RuntimeException {

    public InvalidMerchantException(String message) {
        super(message);
    }


}
