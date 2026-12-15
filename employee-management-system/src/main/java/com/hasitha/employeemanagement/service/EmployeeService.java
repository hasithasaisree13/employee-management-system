package com.hasitha.employeemanagement.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.hasitha.employeemanagement.exception.ResourceNotFoundException;
import com.hasitha.employeemanagement.model.Employee;
import com.hasitha.employeemanagement.repository.EmployeeRepository;

/**
 * Service layer: business logic sits here, between Controller and Repository.
 */
@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id " + id));
    }

    public Employee createEmployee(Employee employee) {
        employee.setId(null); // make sure a new row is created
        return employeeRepository.saveAndFlush(employee);
    }

    public Employee updateEmployee(Long id, Employee details) {
        Employee existing = getEmployeeById(id); // throws 404 if not found
        existing.setName(details.getName());
        existing.setEmail(details.getEmail());
        existing.setDepartment(details.getDepartment());
        existing.setSalary(details.getSalary());
        return employeeRepository.saveAndFlush(existing);
    }

    public void deleteEmployee(Long id) {
        Employee existing = getEmployeeById(id); // throws 404 if not found
        employeeRepository.delete(existing);
    }
}
