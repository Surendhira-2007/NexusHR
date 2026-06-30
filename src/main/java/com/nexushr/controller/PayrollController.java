package com.nexushr.controller;

import com.nexushr.entity.Payroll;
import com.nexushr.service.PayrollService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PayrollController {

    private final PayrollService payrollService;

    public PayrollController(PayrollService payrollService) {
        this.payrollService = payrollService;
    }

    // Payroll Home
    @GetMapping("/payroll")
    public String payrollHome(Model model) {

        model.addAttribute("payrollList", payrollService.getAllPayrolls());

        return "payroll";
    }

    // Open Add Payroll Page
    @GetMapping("/addPayroll")
    public String addPayroll(Model model) {

        model.addAttribute("payroll", new Payroll());

        return "add-payroll";
    }

    // Save Payroll
    @PostMapping("/savePayroll")
    public String savePayroll(@ModelAttribute Payroll payroll) {

        payrollService.savePayroll(payroll);

        return "redirect:/payroll";
    }

    // Delete Payroll
    @GetMapping("/deletePayroll/{id}")
    public String deletePayroll(@PathVariable Long id) {

        payrollService.deletePayroll(id);

        return "redirect:/payroll";
    }
}