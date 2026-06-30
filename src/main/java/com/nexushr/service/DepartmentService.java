package com.nexushr.service;

import com.nexushr.entity.Department;
import com.nexushr.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    // Save Department
    public Department saveDepartment(Department department) {
        return departmentRepository.save(department);
    }

    // Get All Departments
    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    // Get Department By ID
    public Department getDepartmentById(Long id) {
        return departmentRepository.findById(id).orElse(null);
    }

    // Update Department
    public Department updateDepartment(Long id, Department department) {

        Department existing = departmentRepository.findById(id).orElse(null);

        if (existing != null) {
            existing.setDepartmentName(department.getDepartmentName());
            existing.setLocation(department.getLocation());

            return departmentRepository.save(existing);
        }

        return null;
    }

    // Delete Department
    public void deleteDepartment(Long id) {
        departmentRepository.deleteById(id);
    }
}