package com.traore.hr_association.controller;

import com.traore.hr_association.Model.Employee;
import com.traore.hr_association.Service.Implementation.EmployeeServiceImplementation;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("*")
@RequestMapping("/employee")
public class EmployeeControler {
    private final EmployeeServiceImplementation employeeServiceImplementation;


    public EmployeeControler(EmployeeServiceImplementation employeeServiceImplementation) {
        this.employeeServiceImplementation = employeeServiceImplementation;
    }

    @PostMapping("/create")
    public Employee createEmployee(@RequestBody Employee employee) {
        return employeeServiceImplementation.createEmployee(employee);
    }

    @PutMapping("/update/{id}")
    public Employee updateEmployee(@PathVariable Long id, @RequestBody Employee employee) {
        return employeeServiceImplementation.updateEmployeeById(employee.getId(), employee);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEmployee(@PathVariable Long id) {
        employeeServiceImplementation.deleteEmployeeById(id);
    }

    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeServiceImplementation.getAllEmployee();
    }
}
