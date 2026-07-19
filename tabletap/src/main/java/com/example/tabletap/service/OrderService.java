package com.example.tabletap.service;

import com.example.tabletap.dto.CreateOrderRequest;
import com.example.tabletap.dto.OrderResponse;

import java.util.List;

public interface OrderService {

    OrderResponse placeOrder(CreateOrderRequest request);

    OrderResponse getOrderById(Long orderId);

    List<OrderResponse> getAllOrders();

    OrderResponse updateOrder(Long orderId, CreateOrderRequest request);

    void cancelOrder(Long orderId);

}