package com.example.Payment.Exception;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;


@AllArgsConstructor
public class ContentNotFoundException extends RuntimeException{
   public ContentNotFoundException(String message) {
        super(message);
   }
}
