
package com.nexushr.controller;

import com.nexushr.entity.Employee;
import com.nexushr.service.AttendanceService;
import com.nexushr.service.EmployeeService;
import com.nexushr.service.LeaveService;
import com.nexushr.service.PayrollService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import org.springframework.web.multipart.MultipartFile;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Controller
public class EmployeeWebController {

    private final EmployeeService employeeService;
    private final AttendanceService attendanceService;
    private final LeaveService leaveService;
    private final PayrollService payrollService;

    public EmployeeWebController(EmployeeService employeeService,
                                 AttendanceService attendanceService,
                                 LeaveService leaveService,
                                 PayrollService payrollService) {

        this.employeeService = employeeService;
        this.attendanceService = attendanceService;
        this.leaveService = leaveService;
        this.payrollService = payrollService;
    }

    @GetMapping("/")
    public String dashboard(Model model) {

        // Employee Statistics
        model.addAttribute("employeeCount",
                employeeService.getAllEmployees().size());

        model.addAttribute("itCount",
                employeeService.countByDepartment("IT"));

        model.addAttribute("hrCount",
                employeeService.countByDepartment("HR"));

        model.addAttribute("financeCount",
                employeeService.countByDepartment("Finance"));

        // Attendance Statistics
        model.addAttribute("presentCount",
                attendanceService.countByStatus("Present"));

        model.addAttribute("absentCount",
                attendanceService.countByStatus("Absent"));

        // Leave Statistics
        model.addAttribute("pendingLeaves",
                leaveService.countByStatus("Pending"));

        model.addAttribute("approvedLeaves",
                leaveService.countByStatus("Approved"));

        model.addAttribute("rejectedLeaves",
                leaveService.countByStatus("Rejected"));

        // Payroll Statistics
        model.addAttribute("payrollCount",
                payrollService.countPayrolls());

        // Employee Table
        model.addAttribute("employees",
                employeeService.getAllEmployees());

        model.addAttribute("itEmployees", employeeService.countByDepartment("IT"));
        model.addAttribute("hrEmployees", employeeService.countByDepartment("HR"));
        model.addAttribute("financeEmployees", employeeService.countByDepartment("Finance"));
        return "dashboard";
    }

    @GetMapping("/employees")
    public String employees(Model model) {

        model.addAttribute("employees",
                employeeService.getAllEmployees());

        return "employees";
    }

    @GetMapping("/addEmployee")
    public String addEmployee(Model model) {

        model.addAttribute("employee",
                new Employee());

        return "add-employee";
    }

    @PostMapping("/saveEmployee")
    public String saveEmployee(@ModelAttribute Employee employee,
                               @RequestParam("photoFile") MultipartFile photoFile) {

        try {

            if (!photoFile.isEmpty()) {

                String fileName = System.currentTimeMillis() + "_" + photoFile.getOriginalFilename();

                Path uploadPath = Paths.get("src/main/resources/static/uploads");

                if (!Files.exists(uploadPath)) {
                    Files.createDirectories(uploadPath);
                }

                Files.copy(photoFile.getInputStream(),
                        uploadPath.resolve(fileName),
                        StandardCopyOption.REPLACE_EXISTING);

                employee.setPhoto(fileName);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        employeeService.createEmployee(employee);

        return "redirect:/employees";
    }

    @GetMapping("/editEmployee/{id}")
    public String editEmployee(@PathVariable Long id,
                               Model model) {

        model.addAttribute("employee",
                employeeService.getEmployeeById(id));

        return "edit-employee";
    }

    @GetMapping("/profile/{id}")
    public String employeeProfile(@PathVariable Long id,
                                  Model model) {

        model.addAttribute("employee",
                employeeService.getEmployeeById(id));

        return "profile";
    }

    @PostMapping("/updateEmployee")
    public String updateEmployee(@ModelAttribute Employee employee) {

        employeeService.updateEmployee(employee.getId(), employee);

        return "redirect:/employees";
    }

    @GetMapping("/deleteEmployee/{id}")
    public String deleteEmployee(@PathVariable Long id) {

        employeeService.deleteEmployee(id);

        return "redirect:/employees";
    }
}

