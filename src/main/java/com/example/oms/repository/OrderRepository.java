package com.example.oms.repository;

import com.example.oms.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByStatus(String status);

    List<Order> findByOrderName(String orderName);

    List<Order> getOrderByEmployeeEmployeeId(Long employeeId);
}
