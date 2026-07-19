package com.example.tabletap.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderSummaryResponse {

    private Long orderId;

    private String orderNumber;

    private String status;

    private LocalDateTime placedAt;

    private Double totalAmount;

}