package com.orderservice.common.dto;

import com.orderservice.entity.Order;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class TransactionResponse {
    private Order order;
    //private Payment payment;
    private String transactionId;
    private double amount;
    private String message;


}
