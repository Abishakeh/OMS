package com.example.oms.Utilities;

import com.example.oms.enums.EmployeeType;
import com.example.oms.enums.Role;
import com.example.oms.model.Employee;
import com.example.oms.repository.EmployeeRepository;
import jakarta.persistence.EntityNotFoundException;

public class Check {

    private final EmployeeRepository employeeRepository;

    public Check(EmployeeRepository employeeRepository){
        this.employeeRepository = employeeRepository;
    }
}
