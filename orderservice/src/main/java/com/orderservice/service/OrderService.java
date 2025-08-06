package com.orderservice.service;

import com.orderservice.common.dto.Payment;
import com.orderservice.common.dto.TransactionRequest;
import com.orderservice.common.dto.TransactionResponse;
import com.orderservice.entity.Order;
import com.orderservice.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.circuitbreaker.CircuitBreakerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private CircuitBreakerFactory<?, ?> circuitBreakerFactory;

    public TransactionResponse saveOrder(TransactionRequest transactionRequest) {
        Order order = transactionRequest.getOrder();
        orderRepository.save(order);

        Payment payment = transactionRequest.getPayment();
        payment.setOrderId(order.getId());
        payment.setAmount(order.getPrice());

        System.out.println("Calling payment-service with: " + payment);

        // Use CircuitBreaker
        Payment paymentResponse = circuitBreakerFactory
                .create("paymentServiceCB")
                .run(
                        () -> restTemplate.postForObject("http://PAYMENT-SERVICE/payment/doPayment", payment, Payment.class),
                        throwable -> {
                            System.out.println("Fallback triggered due to: " + throwable.getMessage());
                            // You can also log or customize this fallback
                            return new Payment(0, "FAILED", 0, order.getId());
                        }
                );

        String response = paymentResponse.getPaymentStatus().equalsIgnoreCase("success")
                ? "Payment processed successfully"
                : "Failure in payment service";

        return new TransactionResponse(
                order,
                paymentResponse.getTransactionId(),
                paymentResponse.getAmount(),
                response
        );
    }
//    public TransactionResponse saveOrder(TransactionRequest transactionRequest) {
//        try {
//            Order order = transactionRequest.getOrder();
//            orderRepository.save(order);
//
//            Payment payment = transactionRequest.getPayment();
//            payment.setOrderId(order.getId());
//            payment.setAmount(order.getPrice());
//
//            System.out.println("Calling payment-service with: " + payment);
//            //rest call
//            Payment paymentResponse = restTemplate.postForObject("http://PAYMENT-SERVICE/payment/doPayment", payment, Payment.class);
//
//            String response = paymentResponse.getPaymentStatus().equals("success")
//                    ? "Payment processing successfully"
//                    : "Failure in payment api";
//
//            System.out.println("Payment response: " + paymentResponse);
//
//            return new TransactionResponse(order,
//                    paymentResponse.getTransactionId(),
//                    paymentResponse.getAmount(),
//                    response);
//        } catch (Exception e) {
//            e.printStackTrace(); // or use logger
//            throw e;
//        }
//    }
}
