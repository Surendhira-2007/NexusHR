package com.nexushr.controller;

import com.nexushr.service.DepartmentService;
import com.nexushr.service.EmployeeService;
import com.nexushr.service.LeaveService;
import com.nexushr.service.PayrollService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final EmployeeService employeeService;
    private final DepartmentService departmentService;
    private final LeaveService leaveRequestService;
    private final PayrollService payrollService;

    public DashboardController(EmployeeService employeeService,
                               DepartmentService departmentService,
                               LeaveService leaveRequestService,
                               PayrollService payrollService) {

        this.employeeService = employeeService;
        this.departmentService = departmentService;
        this.leaveRequestService = leaveRequestService;
        this.payrollService = payrollService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        model.addAttribute("employeeCount",
                employeeService.getAllEmployees().size());

        model.addAttribute("departmentCount",
                departmentService.getAllDepartments().size());

        model.addAttribute("leaveCount",
                leaveRequestService.getAllLeaves().size());

        model.addAttribute("payrollCount",
                payrollService.getAllPayrolls().size());

        return "dashboard";
    }
}