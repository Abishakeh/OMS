package com.example.oms.service;

import com.example.oms.enums.EmployeeStatus;
import com.example.oms.model.Employee;
import com.example.oms.model.Order;
import com.example.oms.model.User;
import com.example.oms.repository.EmployeeRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public EmployeeService(EmployeeRepository employeeRepository, PasswordEncoder passwordEncoder){
        this.employeeRepository = employeeRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<Employee> findAllEmployee(){
        return employeeRepository.findAll();
    }

    public Employee getEmployee(Long employeeId){
        return employeeRepository.findById(employeeId).orElseThrow(() -> new EntityNotFoundException("Employee with this ID is not found, Please enter the correct ID"));
    }

    public void createEmployee(Employee employee){
        employee.setEmployeeStatus(EmployeeStatus.UNASSIGNED);
        User user = employee.getUser();
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setEmployee(employee);
        employeeRepository.save(employee);
    }

    public void updateEmployee(Long id, Employee employee){

        Employee employee1 = this.employeeRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Employee with this ID is not found, Please enter the correct ID"));
        if(employee.getEmployeeName() != null){
            employee1.setEmployeeName(employee.getEmployeeName());
        }

        if(employee.getOrders() != null){
            employee1.setOrders(employee.getOrders());
        }

        if(employee.getEmployeeStatus() != null){
            employee1.setEmployeeStatus(employee.getEmployeeStatus());
        }

        if(employee.getEmployeeType() != null){
            employee1.setEmployeeType(employee.getEmployeeType());
        }

        if(employee.getAssignedOrders() != null){
            employee1.setAssignedOrder(employee.getAssignedOrders());
        }

        if(employee.getDeliveredOrders() != null){
            employee1.setDeliveredOrders(employee.getDeliveredOrders());
        }

        if(employee.getUser() != null){
            User updatedUserDetails = employee.getUser();
            User currentUserDetails = employee1.getUser();

            if(updatedUserDetails.getUserName() != null){
                currentUserDetails.setUserName(employee.getUser().getUserName());
            }
            if(updatedUserDetails.getPassword() != null){
                currentUserDetails.setPassword(passwordEncoder.encode(updatedUserDetails.getPassword()));
            }
        }

        employeeRepository.save(employee1);

    }

    public void deleteEmployee(Long id){
        employeeRepository.deleteById(id);
    }

    public Set<Order> getEmployeeOrders(Long id){
        Employee employee = employeeRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Employee Not Found"));

        return employee.getOrders();
    }

    public Set<Order> getAssignedOrder(Long id){
        Employee employee = employeeRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Employee Not Found"));

        return employee.getAssignedOrders();
    }

    public Set<Order> getDeliveredOrder(Long id){
        Employee employee = employeeRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Employee Not Found"));

        return employee.getDeliveredOrders();
    }



}
