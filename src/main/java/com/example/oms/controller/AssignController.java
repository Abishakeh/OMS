package com.example.oms.controller;

import com.example.oms.model.Employee;
import com.example.oms.service.AssignService;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/Assign")
@RestController
public class AssignController {

    AssignService assignService;

    public AssignController(AssignService assignService){
        this.assignService = assignService;
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    @GetMapping()
    public List<Employee> getAllAvailableEmployee(){
        return assignService.getAllAssignableEmployee();
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    @PutMapping("/assignEmployee")
    public ResponseEntity assignEmployee(@RequestParam Long employeeId, @RequestParam Long orderId){
        return ResponseEntity.ok(
                assignService.assignEmployee(employeeId, orderId)
        );
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'DELIVERY')")
    @PutMapping("/deliverOrder")
    public ResponseEntity deliverOrder(@RequestParam Long employeeId, @RequestParam Long orderId){
        return ResponseEntity.ok(
                assignService.orderDelivered(employeeId, orderId)
        );
    }

}
