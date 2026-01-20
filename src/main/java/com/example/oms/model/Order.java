package com.example.oms.model;

import com.example.oms.enums.OrderStatus;
import jakarta.persistence.*;

import java.sql.SQLOutput;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderId;

    private String orderName;

    private int quantity;


    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    private LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "AssignedEmployee")
    private Employee employee;

    private LocalDateTime deliveredAt;

    @ManyToOne
    @JoinColumn(name = "assigned_by")
    private Employee assignedBy;

    @ManyToOne
    @JoinColumn(name = "delivered_by")
    private Employee deliveredBy;



    public Order(){
        this.createdAt = LocalDateTime.now();
        this.status = OrderStatus.NEW;
    }


    public Long getOrderId(){
        return this.orderId;
    }

    public String getOrderName(){
        return this.orderName;
    }

    public int getQuantity(){
        return this.quantity;
    }


    public OrderStatus getStatus(){
        return status;
    }

    public LocalDateTime getCreatedAt(){
        return createdAt;
    }

    public Employee getEmployee(){
        return this.employee;
    }

    public LocalDateTime getDeliveredAt(){
        return this.deliveredAt;
    }

    public Employee getAssignedBy() {
        return assignedBy;
    }

    public Employee getDeliveredBy() {
        return deliveredBy;
    }

    public void setDeliveredBy(Employee deliveredBy) {
        this.deliveredBy = deliveredBy;
    }

    public void setAssignedBy(Employee assignedBy) {
        this.assignedBy = assignedBy;
    }

    public void setStatus(OrderStatus status){
        this.status = status;
    }

    public void setOrderName(String orderName){
        if(orderName != null) {
            this.orderName = orderName;
        }else{
            System.out.println("The order name is null");
        }
    }

    public void setQuantity(int quantity){
        this.quantity = quantity;
    }

    public void setEmployee(Employee employee){
        this.employee = employee;
    }

    public void setDeliveredAt(LocalDateTime deliveredAt){
        this.deliveredAt = deliveredAt;
    }


    @Override
    public boolean equals(Object o){
        if (this == o){
            return true;
        }
        else if(! (o instanceof Order)){
            return false;
        }

        Order other = (Order) o;

        return orderId != null && orderId.equals(other.orderId);
    }

    @Override
    public int hashCode(){
        return getClass().hashCode();
    }

}
