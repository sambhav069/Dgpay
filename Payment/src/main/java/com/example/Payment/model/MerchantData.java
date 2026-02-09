package com.example.Payment.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "merchant_data")
public class MerchantData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String merchantId;

    @NotBlank
    private String merchantName;

    @Email
    @NotBlank
    private String merchantEmail;

    @NotBlank
    private String merchantPhone;

    @NotNull
    private Boolean active;

    @NotNull
    @JsonIgnore
    private String merchantSecret;
}
