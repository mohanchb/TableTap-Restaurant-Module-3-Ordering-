package com.example.tabletap.service;

import com.example.tabletap.dto.CreateOrderItemRequest;
import com.example.tabletap.dto.CreateOrderRequest;
import com.example.tabletap.dto.OrderResponse;
import com.example.tabletap.entity.OrderItem;
import com.example.tabletap.entity.Orders;
import com.example.tabletap.exception.ResourceNotFoundException;
import com.example.tabletap.mapper.OrderMapper;
import com.example.tabletap.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;

    public OrderServiceImpl(OrderRepository orderRepository,
                            OrderMapper orderMapper) {
        this.orderRepository = orderRepository;
        this.orderMapper = orderMapper;
    }

    @Override
    public OrderResponse placeOrder(CreateOrderRequest request) {

        Orders order = new Orders();

        order.setOrderNumber(generateOrderNumber());
        order.setStatus("PLACED");
        order.setPlacedAt(LocalDateTime.now());
        order.setNote(request.getNote());
        order.setOrderItems(new ArrayList<>());

        for (CreateOrderItemRequest itemRequest : request.getItems()) {

            OrderItem item = new OrderItem();

            item.setOrder(order);
            item.setItemName(itemRequest.getItemName());
            item.setQuantity(itemRequest.getQuantity());
            item.setUnitPrice(itemRequest.getUnitPrice());
            item.setItemStatus("PENDING");
            item.setSpecialInstructions(itemRequest.getSpecialInstructions());
            item.calculateLineTotal();

            order.getOrderItems().add(item);
        }

        Orders savedOrder = orderRepository.save(order);

        return orderMapper.toResponse(savedOrder);
    }

    @Override
    @Transactional(readOnly = true)
    public OrderResponse getOrderById(Long orderId) {

        Orders order = orderRepository.findById(orderId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Order not found with ID : " + orderId));

        return orderMapper.toResponse(order);
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrderResponse> getAllOrders() {

        List<OrderResponse> responses = new ArrayList<>();

        for (Orders order : orderRepository.findAll()) {
            responses.add(orderMapper.toResponse(order));
        }

        return responses;
    }

    @Override
    public OrderResponse updateOrder(Long orderId,
                                     CreateOrderRequest request) {

        Orders order = orderRepository.findById(orderId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Order not found with ID : " + orderId));

        order.getOrderItems().clear();

        for (CreateOrderItemRequest itemRequest : request.getItems()) {

            OrderItem item = new OrderItem();

            item.setOrder(order);
            item.setItemName(itemRequest.getItemName());
            item.setQuantity(itemRequest.getQuantity());
            item.setUnitPrice(itemRequest.getUnitPrice());
            item.setItemStatus("PENDING");
            item.setSpecialInstructions(itemRequest.getSpecialInstructions());
            item.calculateLineTotal();

            order.getOrderItems().add(item);
        }

        order.setNote(request.getNote());

        Orders updatedOrder = orderRepository.save(order);

        return orderMapper.toResponse(updatedOrder);
    }

    @Override
    public void cancelOrder(Long orderId) {

        Orders order = orderRepository.findById(orderId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Order not found with ID : " + orderId));

        orderRepository.delete(order);
    }

    private String generateOrderNumber() {

        return "ORD-"
                + UUID.randomUUID()
                .toString()
                .substring(0, 8)
                .toUpperCase();
    }
}