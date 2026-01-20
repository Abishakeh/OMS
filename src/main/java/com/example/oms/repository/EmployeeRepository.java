package com.example.oms.repository;

import com.example.oms.enums.EmployeeStatus;
import com.example.oms.model.Employee;
import com.example.oms.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Set;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    List<Employee> findEmployeeByEmployeeStatus(EmployeeStatus employeeStatus);
}
