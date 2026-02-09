package com.example.Payment.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MerchantDetail {

    @NotBlank
    private String merchantId;

    @NotBlank
    private String merchantName;

    @Email
    @NotBlank
    private String merchantEmail;

    @NotBlank
    private String merchantPhone;

}
