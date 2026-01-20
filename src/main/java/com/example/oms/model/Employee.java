package com.example.oms.model;

import com.example.oms.enums.EmployeeStatus;
import com.example.oms.enums.EmployeeType;
import com.example.oms.enums.Role;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "employees")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long employeeId;

    private String employeeName;

    @JsonIgnore
    @OneToMany(mappedBy = "employee")
    private Set<Order> orders = new HashSet<>();

    @JsonIgnore
    @OneToMany(mappedBy = "assignedBy")
    private Set<Order> assignedOrders = new HashSet<>();

    @JsonIgnore
    @OneToMany(mappedBy = "deliveredBy")
    private Set<Order> deliveredOrders = new HashSet<>();

    @Enumerated(EnumType.STRING)
    private EmployeeType employeeType;

    @Enumerated(EnumType.STRING)
    private EmployeeStatus employeeStatus;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    public Employee() {
        this.employeeStatus = EmployeeStatus.UNASSIGNED;
    }

    public Long getEmployeeId(){
        return employeeId;
    }

    public String getEmployeeName(){
        return employeeName;
    }

    public Set<Order> getOrders(){
        return orders;
    }

    public EmployeeType getEmployeeType() {
        return employeeType;
    }

    public Set<Order> getAssignedOrders(){
        return assignedOrders;
    }


    public EmployeeStatus getEmployeeStatus() {
        return employeeStatus;
    }

    public Set<Order> getDeliveredOrders() {
        return deliveredOrders;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setDeliveredOrders(Set<Order> deliveredOrders) {
        this.deliveredOrders = deliveredOrders;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public void setOrders(Set<Order> orders) {
        this.orders = orders;
    }

    public void setEmployeeType(EmployeeType employeeType) {
        this.employeeType = employeeType;
    }

    public void setAssignedOrder(Set<Order> assignedOrders){
        this.assignedOrders = assignedOrders;
    }

    public void setEmployeeStatus(EmployeeStatus employeeStatus) {
        this.employeeStatus = employeeStatus;
    }
}
