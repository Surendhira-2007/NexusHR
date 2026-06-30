package com.nexushr.service;

import com.nexushr.entity.Employee;
import com.nexushr.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    // Save Employee (used by Web Controller)
    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    // Create Employee (used by REST Controller)
    public Employee createEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    // Get All Employees
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    // Get Employee By ID
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id).orElse(null);
    }

    // Update Employee
    public Employee updateEmployee(Long id, Employee employee) {
        employee.setId(id);
        return employeeRepository.save(employee);
    }

    // Delete Employee
    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }

    // Dashboard Statistics
    public long countEmployees() {
        return employeeRepository.count();
    }

    public long countByDepartment(String department) {
        return employeeRepository.findAll()
                .stream()
                .filter(e -> e.getDepartment() != null &&
                        e.getDepartment().equalsIgnoreCase(department))
                .count();
    }
}