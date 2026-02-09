//package com.example.Payment;
//
//import com.example.Payment.dto.OrderEvent;
//import com.example.Payment.dto.OrderProcessDto;
//import com.example.Payment.controller.request.OrderRequest;
//import lombok.RequiredArgsConstructor;
//import org.springframework.kafka.core.KafkaTemplate;
//import org.springframework.stereotype.Service;
//
//@Service
//@RequiredArgsConstructor
//public class KafkaProducerService {
//
//    private final KafkaTemplate<String, OrderEvent> kafkaTemplate;
//
//    private static final String TOPIC = "order-created-topic";
//
//    public void sendMessage(OrderEvent event) {
//
//        kafkaTemplate.send(TOPIC, event.getOrderId(), event)
//                .whenComplete((result, ex) -> {
//
//                    if (ex != null) {
//                        System.err.println("Kafka send failed: "
//                                + ex.getMessage());
//                        return;
//                    }
//
//                    var meta = result.getRecordMetadata();
//
//                    System.out.println("Kafka sent → topic="
//                            + meta.topic()
//                            + " partition="
//                            + meta.partition()
//                            + " offset="
//                            + meta.offset());
//                });
//    }
//}
//
//
