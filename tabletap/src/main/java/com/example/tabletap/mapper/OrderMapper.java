package com.example.tabletap.mapper;

import com.example.tabletap.dto.OrderItemResponse;
import com.example.tabletap.dto.OrderResponse;
import com.example.tabletap.dto.OrderSummaryResponse;
import com.example.tabletap.entity.OrderItem;
import com.example.tabletap.entity.Orders;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class OrderMapper {

    public OrderResponse toResponse(Orders order) {

        if (order == null) {
            return null;
        }

        OrderResponse response = new OrderResponse();

        response.setOrderId(order.getOrderId());
        response.setOrderNumber(order.getOrderNumber());
        response.setStatus(order.getStatus());
        response.setPlacedAt(order.getPlacedAt());
        response.setNote(order.getNote());

        List<OrderItemResponse> itemResponses = new ArrayList<>();
        double totalAmount = 0.0;

        if (order.getOrderItems() != null) {

            for (OrderItem item : order.getOrderItems()) {

                itemResponses.add(toItemResponse(item));

                if (item.getLineTotal() != null) {
                    totalAmount += item.getLineTotal();
                }
            }
        }

        response.setItems(itemResponses);
        response.setTotalAmount(totalAmount);

        return response;
    }

    public OrderItemResponse toItemResponse(OrderItem item) {

        if (item == null) {
            return null;
        }

        OrderItemResponse response = new OrderItemResponse();

        response.setOrderItemId(item.getOrderItemId());
        response.setItemName(item.getItemName());
        response.setQuantity(item.getQuantity());
        response.setUnitPrice(item.getUnitPrice());
        response.setLineTotal(item.getLineTotal());
        response.setItemStatus(item.getItemStatus());
        response.setSpecialInstructions(item.getSpecialInstructions());

        return response;
    }

    public OrderSummaryResponse toSummaryResponse(Orders order) {

        if (order == null) {
            return null;
        }

        OrderSummaryResponse response = new OrderSummaryResponse();

        response.setOrderId(order.getOrderId());
        response.setOrderNumber(order.getOrderNumber());
        response.setStatus(order.getStatus());
        response.setPlacedAt(order.getPlacedAt());

        double totalAmount = 0.0;

        if (order.getOrderItems() != null) {

            for (OrderItem item : order.getOrderItems()) {

                if (item.getLineTotal() != null) {
                    totalAmount += item.getLineTotal();
                }
            }
        }

        response.setTotalAmount(totalAmount);

        return response;
    }
}