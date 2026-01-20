package com.example.oms.service;

import com.example.oms.enums.EmployeeStatus;
import com.example.oms.enums.EmployeeType;
import com.example.oms.enums.OrderStatus;
import com.example.oms.enums.Role;
import com.example.oms.model.Employee;
import com.example.oms.model.Order;
import com.example.oms.repository.EmployeeRepository;
import com.example.oms.repository.OrderRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AssignService {

    private final EmployeeRepository employeeRepository;
    private final OrderRepository orderRepository;

    @Autowired
    public AssignService(EmployeeRepository employeeRepository, OrderRepository orderRepository){
        this.employeeRepository = employeeRepository;
        this.orderRepository = orderRepository;
    }

    public List<Employee> getAllAssignableEmployee(){
        return employeeRepository.findEmployeeByEmployeeStatus(EmployeeStatus.UNASSIGNED);
    }


    @Transactional
    public String assignEmployee(Long employeeId, Long orderId){
        Employee employee = employeeRepository.findById(employeeId).orElseThrow(() -> new EntityNotFoundException("No Employee with the ID"+ employeeId +" found"));
        Order order = orderRepository.findById(orderId).orElseThrow(() -> new EntityNotFoundException("No Order with the ID "+orderId+" found"));

        if(canAssignOrderToEmployee(order, employee)){
            order.setEmployee(employee);
            order.setStatus(OrderStatus.ASSIGNED);
            order.setAssignedBy(employee);
            employee.setEmployeeStatus(EmployeeStatus.ASSIGNED);
            return "Order "+order.getOrderId()+ " has been Assigned to Employee "+employee.getEmployeeId();
        }
        return "Order cannot be assigned to the employee. Please Check if the order or employee is free";
    }

    public boolean canAssignOrderToEmployee(Order order, Employee employee){
        return order.getStatus() == OrderStatus.NEW && employee.getEmployeeType() == EmployeeType.DELIVERY && employee.getEmployeeStatus() == EmployeeStatus.UNASSIGNED;
    }

    @Transactional
    public String orderDelivered (Long employeeId, Long orderId){
        Employee employee =employeeRepository.findById(employeeId).orElseThrow( () -> new EntityNotFoundException("Employee not found"));
        Order order = orderRepository.findById(orderId).orElseThrow(() -> new EntityNotFoundException("Order not found"));

        if(confirmDeliveryPerson(employee, order)){
            employee.setEmployeeStatus(EmployeeStatus.UNASSIGNED);
            order.setDeliveredAt(LocalDateTime.now());
            order.setDeliveredBy(employee);
            order.setStatus(OrderStatus.DELIVERED);
            return "Order has been delivered.";
        }

        return " Error: Order cannot be delivered ";
    }

    public boolean confirmDeliveryPerson(Employee employee, Order order){
        return employee.getEmployeeStatus() == EmployeeStatus.ASSIGNED && employee.getEmployeeType() == EmployeeType.DELIVERY && order.getStatus() == OrderStatus.ASSIGNED;
    }


}
