package com.traore.hr_association.Service.Implementation;

import com.traore.hr_association.Model.Employee;
import com.traore.hr_association.Repository.EmployeeRepository;
import com.traore.hr_association.Service.EmployeeServices;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
@Transactional
public class EmployeeServiceImplementation implements EmployeeServices {
    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImplementation(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public List<Employee> getAllEmployee() {
        return employeeRepository.findAll();
    }

    @Override
    public Optional<Employee> getEmployeeById(Long id) {
        return employeeRepository.findById(id);
    }

    @Override
    public void deleteEmployeeById(Long id) {
        employeeRepository.deleteById(id);
    }

    @Override
    public Employee updateEmployeeById(Long id, Employee employee) {
         Employee employeeSave = employeeRepository.findById(id).orElseThrow(()-> new RuntimeException("Employee Introuvable"));
         employeeSave.setNom(employee.getNom());
         employeeSave.setPrenom(employee.getPrenom());
         employeeSave.setEmail(employee.getEmail());
         employeeSave.setPoste(employee.getPoste());
         employeeSave.setSalaire(employee.getSalaire());
         return employeeRepository.save(employeeSave);
    }

    @Override
    public Employee createEmployee(Employee employee) {
        Employee employeeCreate = employeeRepository.save(employee);
        return employeeCreate;
    }
}
