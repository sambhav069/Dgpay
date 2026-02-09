package com.example.Payment.controller.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class SaleRequest {


    private String instrumentType;   // DC, CC, UPI, NB etc

    private Long amount;

    private String paymentReferenceId;

    @Valid
    private CardDataDTO data;

    private String OrderId;


}


@Data
class CardDataDTO {


    @Size(min = 13, max = 19)
    private String cardNo;


    private String expiry;   // MM/YY or MM/YYYY


    @Size(min = 3, max = 4)
    private String cvv;


    private String nameOnCard;
}

