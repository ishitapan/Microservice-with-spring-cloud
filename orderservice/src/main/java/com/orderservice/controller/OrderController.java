package com.orderservice.controller;

import com.orderservice.common.dto.Payment;
import com.orderservice.common.dto.TransactionRequest;
import com.orderservice.common.dto.TransactionResponse;
import com.orderservice.entity.Order;
import com.orderservice.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Random;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

//    @Autowired
//    private RestTemplate restTemplate;
    @GetMapping("/payment-fallback")
    public ResponseEntity<String> paymentFallback() {
        return ResponseEntity.ok("Payment Service is currently down. Please try later.");
    }

    @PostMapping("/bookOrder")
    private TransactionResponse saveOrder(@RequestBody TransactionRequest transactionRequest){

        return orderService.saveOrder(transactionRequest);
        //do rest call to payment and pass the order id
    }


}