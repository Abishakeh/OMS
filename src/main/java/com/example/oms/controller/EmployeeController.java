package com.example.oms.controller;

import com.example.oms.model.Employee;
import com.example.oms.model.Order;
import com.example.oms.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    private final EmployeeService employeeService;

    @Autowired
    public EmployeeController(EmployeeService employeeService){
        this.employeeService = employeeService;
    }

    @GetMapping
    public List<Employee> getAllEmployees(){
        return employeeService.findAllEmployee();
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    @GetMapping("/{id}")
    public Employee getEmployee(@PathVariable Long id){
        return employeeService.getEmployee(id);
    }

    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    @PostMapping("/create")
    public void createEmployee(@RequestBody Employee employee){
        employeeService.createEmployee(employee);
    }

    @PreAuthorize("hasAnyRole('ADMIN')")
    @PutMapping("/update/{Id}")
    public void updateEmployeeData(@PathVariable Long Id, @RequestBody Employee employee){
        employeeService.updateEmployee(Id,employee);
    }

    @PreAuthorize("hasAnyRole('ADMIN')")
    @DeleteMapping("/delete/{id}")
    public void deleteEmployee(@PathVariable Long id){
        employeeService.deleteEmployee(id);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    @GetMapping("/{id}/employeeOrders")
    public Set<Order> employeeOrder(@PathVariable Long id){
        return employeeService.getEmployeeOrders(id);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    @GetMapping("/{id}/assignedOrders")
    public Set<Order> assignedOrders(@PathVariable Long id){
        return employeeService.getAssignedOrder(id);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    @GetMapping("/{id}/deliveredOrders")
    public Set<Order> deliveredOrder(@PathVariable Long id){
        return employeeService.getDeliveredOrder(id);
    }


}
