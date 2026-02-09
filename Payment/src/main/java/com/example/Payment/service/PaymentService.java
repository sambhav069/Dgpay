package com.example.Payment.service;

import com.example.Payment.Exception.ContentNotFoundException;
import com.example.Payment.Exception.InvalidDataException;
import com.example.Payment.Exception.InvalidMerchantException;
import com.example.Payment.controller.request.SaleRequest;
import com.example.Payment.dto.MerchantDetail;
import com.example.Payment.controller.request.OrderRequest;
import com.example.Payment.enums.PaymentStatus;
import com.example.Payment.model.MerchantData;
import com.example.Payment.model.PaymentData;
import com.example.Payment.repositroy.MechantRepository;
import com.example.Payment.repositroy.PaymentRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@Slf4j
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private MechantRepository merchantRepository;

    @Autowired
    private ObjectMapper objectMapper;

    public MerchantDetail merchantValidation(String merchantId, String merchantSecret) {
        // Implement your merchant validation logic here
        // For example, you can check the clientId and clientSecret against a database or an external service
//        MerchantData merchantData;
//        try {
//          merchantData  = merchantRepository.findByMerchantIdAndActiveAndMerchantSecret(merchantId , true, merchantSecret);
//        }
//        catch (ContentNotFoundException e){
//            throw new RuntimeException("Sent invalid credentials or Merchant is inactive ");
//        }

        Optional<MerchantData> merchantData =
                merchantRepository
                        .findByMerchantIdAndActiveAndMerchantSecret(
                                merchantId, true, merchantSecret
                        );
//                        .orElseThrow(() ->
//                                new InvalidMerchantException("Merchant not found or Invalid merchant ")
//                        );

        merchantData.ifPresentOrElse(
                exist -> {
                    if (!exist.getActive() || !exist.getMerchantSecret().equals(merchantSecret)) {
                        throw new InvalidMerchantException("Merchant is inactive or invalid credentials");
                    }
                },
                () -> {
                    log.info("Invalid merchant credentials for merchantId: {}", merchantId);
                    throw new ContentNotFoundException("Merchant not found");
                }
        );

        return MerchantDetail.builder()
                .merchantId(merchantId)
                .merchantEmail(merchantData.get().getMerchantEmail())
                .merchantName(merchantData.get().getMerchantName())
                .merchantPhone(merchantData.get().getMerchantPhone())
                .build();
    }

    public String processOrder(
            MerchantDetail merchantDetail,
            OrderRequest orderRequest) {

        // check existing payment
        Optional<PaymentData> order = paymentRepository.findByOrderId(orderRequest.getOrderId());
                order.ifPresent(existing -> {
                    throw new RuntimeException(
                            "Order Already exist for order id:"+orderRequest.getOrderId()
                    );
                });

        // continue if not found

        Optional<MerchantData> merchant = merchantRepository.
                findByMerchantId(merchantDetail.getMerchantId());

        merchant.ifPresentOrElse(existing -> {
            if(!existing.getActive() || !existing.getMerchantSecret().equals(merchantDetail.getMerchantId())){
                throw new InvalidMerchantException("Merchant is inactive or invalid credentials");
            }
        }, () -> {
            throw new ContentNotFoundException("Merchant not found");
        });


        ObjectNode merchantJson = objectMapper.valueToTree(merchant);
        if(merchant.isPresent()){

            merchantJson.put("merchantId", merchant.get().getId());
            merchantJson.put("merchantName", merchant.get().getMerchantName());
            merchantJson.put("merchantEmail", merchant.get().getMerchantEmail());
            merchantJson.put("merchantPhone", merchant.get().getMerchantPhone());
        }

        String paymentRefId = "PAY-"+System.currentTimeMillis()+(int)(Math.random() * 1000);
        PaymentData paymentData = PaymentData.builder()
                .orderId(orderRequest.getOrderId())
                .amount(orderRequest.getAmount())
                .merchantSnapshot(merchantJson)
                .status(PaymentStatus.CREATED)
                .customerEmail(orderRequest.getCustomerEmail())
                .paymentReferenceId(paymentRefId)
                .build();

        return paymentRepository.save(paymentData).getPaymentReferenceId();

    }

    public String processPayment (SaleRequest request , MerchantDetail merchantDetail){

        Optional<PaymentData> paymentData = paymentRepository.
                findBypaymentReferenceId(request.getPaymentReferenceId())
                ;

        if(paymentData.isEmpty()){
            throw new DuplicateKeyException("Payment reference id is already present");
        }
        if(!paymentData.get().getAmount().equals(request.getAmount()))
        {
            throw new InvalidDataException("Payment amount mismatch for payment reference id:"+request.getPaymentReferenceId());
        }

//        paymentData.ifPresentOrElse(
//                exist -> {
//                    throw new DuplicateKeyException("Payment already exist for payment reference id:"+request.getPaymentReferenceId());
//                }
//                , ()
//        );

//        we have merchant payment now after all checks we will proceed
//        to find acquirer via rule engine and get redirect url
//        then get a webhook and return url to client to redirect for payment
//        and publish kafka message and send an email

        return "Payment Processed Successfully";
    }

}


