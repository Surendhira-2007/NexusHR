package com.nexushr.service;

import com.nexushr.entity.Payroll;
import com.nexushr.repository.PayrollRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PayrollService {

    private final PayrollRepository payrollRepository;

    public PayrollService(PayrollRepository payrollRepository) {
        this.payrollRepository = payrollRepository;
    }

    // Get all payroll records
    public List<Payroll> getAllPayrolls() {
        return payrollRepository.findAll();
    }

    // Save payroll
    public Payroll savePayroll(Payroll payroll) {
        return payrollRepository.save(payroll);
    }

    // Delete payroll
    public void deletePayroll(Long id) {
        payrollRepository.deleteById(id);
    }

    // Get payroll by ID
    public Payroll getPayrollById(Long id) {
        return payrollRepository.findById(id).orElse(null);
    }

    // Update payroll
    public Payroll updatePayroll(Long id, Payroll payroll) {
        payroll.setId(id);
        return payrollRepository.save(payroll);
    }

    // Dashboard Count
    public long countPayrolls() {
        return payrollRepository.count();
    }
}