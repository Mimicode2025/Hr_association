package com.traore.hr_association.Service;

import com.traore.hr_association.Model.Employee;

import java.util.List;
import java.util.Optional;

public interface EmployeeServices {
    List<Employee> getAllEmployee();
    Optional<Employee> getEmployeeById(Long id);
    void deleteEmployeeById(Long id);
    Employee updateEmployeeById(Long id, Employee employee);
    Employee createEmployee(Employee employee);
}
