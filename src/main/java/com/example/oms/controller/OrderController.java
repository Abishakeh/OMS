package com.example.oms.controller;

import com.example.oms.model.Employee;
import com.example.oms.model.Order;
import com.example.oms.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    @Autowired
    public OrderController(OrderService orderService){
        this.orderService = orderService;
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    @GetMapping
    public List<Order> getAllOrders(){
        return orderService.findAll();
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    @PostMapping("/createOrder")
    public void createOrder(@RequestBody Order order){
        orderService.createOrder(order);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    @PutMapping("/update/{id}")
    public void updateOrder(@PathVariable Long id, @RequestBody Order updatedOrder){
        orderService.updateOrder(id,updatedOrder);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    @GetMapping("/{id}")
    public Order getOrder(@PathVariable Long id){
        return orderService.findById(id);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    @GetMapping("/OrderByStatus")
    public List<Order> getOrderByStatus(@RequestParam String status){
        return orderService.findByStatus(status);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    @GetMapping("/orderByName")
    public List<Order> findByOrderName(@RequestParam String orderName){
        return orderService.findByOrderName(orderName);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    @GetMapping("/{employeeId}/OrderByEmployee")
    public List<Order> findByEmployee(@PathVariable Long employeeId){
        return orderService.findByEmployeeId(employeeId);
    }

}
