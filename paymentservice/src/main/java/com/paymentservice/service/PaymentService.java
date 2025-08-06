package com.paymentservice.service;

import com.paymentservice.entity.Payment;
import com.paymentservice.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;
import java.util.UUID;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    private static boolean firstCall = true;
    private static final Random random = new Random();

    public Payment doPayment(Payment payment){
        payment.setPaymentStatus(paymentProcessing());
        payment.setTransactionId(UUID.randomUUID().toString());
        return paymentRepository.save(payment);
    }
    public String paymentProcessing(){
        //api should be callEd from 3rd party api
            if (firstCall) {
                firstCall = false;
                return "success";
            }
            return random.nextBoolean() ? "success" : "false";

    }
    public List<Payment> findPaymentHistoryByOrderId(int orderId){

        return paymentRepository.findByOrderId(orderId);
    }
    
    
}
