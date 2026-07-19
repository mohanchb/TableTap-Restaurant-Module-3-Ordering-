package com.example.tabletap.repository;

import com.example.tabletap.entity.Orders;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Orders, Long> {

    List<Orders> findByStatus(String status);

    Orders findByOrderNumber(String orderNumber);

}