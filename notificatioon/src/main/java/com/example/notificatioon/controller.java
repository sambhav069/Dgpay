//package com.example.notificatioon;
//
//import com.example.notificatioon.service.NotificationService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//@RequestMapping("/api/notification")
//public class controller {
//
//    @Autowired
//    NotificationService NotificationService;
//
//    @PostMapping
//    public void sendNotification(@RequestBody NotificationRequest request) {
//          NotificationService.sendNotification(request.getEmail() ,request request.getMessage());
//    }
//}
