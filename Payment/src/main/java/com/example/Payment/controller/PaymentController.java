package com.example.Payment.controller;

import com.example.Payment.controller.request.OrderRequest;
import com.example.Payment.controller.request.SaleRequest;
import com.example.Payment.controller.response.OrderResponse;
import com.example.Payment.dto.*;
import com.example.Payment.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/payment")
@RestController
public class PaymentController {

    @Autowired
    private PaymentService paymentservice;

    @PostMapping("/order")
    public ResponseEntity<ApiResponse> orderinit(
            @RequestBody OrderRequest request,
            @RequestHeader(value = "merchant-id") String merchantId,
            @RequestHeader(value = "merchant-secret") String merchantSecret
    ) {


        if(merchantId.isBlank() || merchantSecret.isBlank()){
            throw new IllegalArgumentException("Client Id or Client Secret is missing");
        }

//        MerchantDetail merchantDetail;
//        try {
//             merchantDetail= paymentservice.merchantValidation(merchantId, merchantSecret);
//        }
//        catch (Exception e){
//            return OrderResponse.builder()
//                    .errorMessage(e.getMessage())
//                    .build();
//        }

//        String paymentRefrenceId;
//
//        try {
//
//            paymentRefrenceId = paymentservice.processOrder(merchantDetail, request);
//        }
//        catch (Exception e){
//            return OrderResponse.builder()
//                    .errorMessage(e.getMessage())
//                    .build();
//        }

        MerchantDetail merchantDetail = paymentservice.merchantValidation(merchantId, merchantSecret);
        String paymentRefrenceId = paymentservice.processOrder(merchantDetail, request);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body (ApiResponse.builder()
                        .status(new StatusResponse("Order Created Successfully"))
                        .response(OrderResponse.builder()
                                .PaymentRefrenceId(paymentRefrenceId)
                                .build())
                        .build());


//        return OrderResponse.builder()
//                .PaymentRefrenceId(paymentRefrenceId)
//                .build();
    }

    @PostMapping("/pay")
    public ResponseEntity<ApiResponse> saleinit(@RequestHeader(value = "merchant-id") String merchantId,
                                                                   @RequestHeader(value = "merchant-secret") String merchantSecret,
                                                                   @RequestBody SaleRequest request){


        if(merchantId.isBlank() || merchantSecret.isBlank()){
            throw new IllegalArgumentException("Client Id or Client Secret is missing");
        }

        MerchantDetail merchantDetail = paymentservice.merchantValidation(merchantId, merchantSecret);

        String url = paymentservice.processPayment(request, merchantDetail);

        return ResponseEntity
                .status(HttpStatus.PERMANENT_REDIRECT)
                .body(ApiResponse.builder()
                        .status(new StatusResponse("Payment Processed Successfully"))
                        .response(url)
                        .build());




    }
}
