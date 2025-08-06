package com.paymentservice.controller;

import com.paymentservice.entity.Payment;
import com.paymentservice.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payment")
public class PaymentController {

//    @Autowired
//    private RestTemplate restTemplate;

    @Autowired
    private PaymentService paymentService;

    @PostMapping(value = "/doPayment")
    public Payment doPayment(@RequestBody Payment payment){
        return paymentService.doPayment(payment);
    }
    @GetMapping(value="/{orderId}")
    public List<Payment> findPaymentHistoryByOrderId(@PathVariable int orderId){
        return paymentService.findPaymentHistoryByOrderId(orderId);
    }



}