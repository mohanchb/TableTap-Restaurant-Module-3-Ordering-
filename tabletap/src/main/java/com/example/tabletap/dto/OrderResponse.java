package com.example.tabletap.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponse {

    private Long orderId;

    private String orderNumber;

    private String status;

    private LocalDateTime placedAt;

    private String note;

    private List<OrderItemResponse> items;

    private Double totalAmount;

}