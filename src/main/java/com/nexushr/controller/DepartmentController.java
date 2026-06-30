package com.nexushr.controller;

import com.nexushr.entity.Department;
import com.nexushr.service.DepartmentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    // Display all departments
    @GetMapping("/departments")
    public String viewDepartments(Model model) {
        model.addAttribute("departments", departmentService.getAllDepartments());
        return "departments";
    }

    // Show Add Department Form
    @GetMapping("/addDepartment")
    public String addDepartmentForm(Model model) {
        model.addAttribute("department", new Department());
        return "add-department";
    }

    // Save Department
    @PostMapping("/saveDepartment")
    public String saveDepartment(@ModelAttribute Department department) {
        departmentService.saveDepartment(department);
        return "redirect:/departments";
    }

    // Delete Department
    @GetMapping("/deleteDepartment/{id}")
    public String deleteDepartment(@PathVariable Long id) {
        departmentService.deleteDepartment(id);
        return "redirect:/departments";
    }
}