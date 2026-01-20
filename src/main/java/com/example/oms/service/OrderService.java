package com.example.oms.service;

import com.example.oms.model.Order;
import com.example.oms.repository.OrderRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    private final OrderRepository orderRepository;

    @Autowired
    public OrderService(OrderRepository orderRepository){
        this.orderRepository = orderRepository;
    }

    public void createOrder(Order order){
        orderRepository.save(order);
    }

    public List<Order> findAll(){
        return orderRepository.findAll();
    }

    public void updateOrder(Long id ,Order updatedOrder){
        Order existingOrder = orderRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Order with this ID is not found, Please enter the correct ID"));

        existingOrder.setOrderName(updatedOrder.getOrderName());
        existingOrder.setDeliveredAt(updatedOrder.getDeliveredAt());
        existingOrder.setQuantity(updatedOrder.getQuantity());
        existingOrder.setStatus(updatedOrder.getStatus());
        existingOrder.setEmployee(updatedOrder.getEmployee());

        orderRepository.save(existingOrder);
    }

    public Order findById(Long id){
        return orderRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Order with this ID is not found, Please enter the correct ID"));
    }

    public List<Order> findByStatus(String status){
        return orderRepository.findByStatus(status);
    }

    public List<Order> findByOrderName(String orderName){
        return orderRepository.findByOrderName(orderName);
    }

    public List<Order> findByEmployeeId(Long employeeId){
        return orderRepository.getOrderByEmployeeEmployeeId(employeeId);
    }


}
