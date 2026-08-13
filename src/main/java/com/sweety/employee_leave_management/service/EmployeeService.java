package com.sweety.employee_leave_management.service;

import com.sweety.employee_leave_management.entity.Employee;

import java.util.List;

public interface EmployeeService {

    List<Employee> getAllEmployees();

    Employee saveEmployee(Employee employee);

    void deleteEmployee(Long id);

    Employee getEmployeeById(Long id);
}