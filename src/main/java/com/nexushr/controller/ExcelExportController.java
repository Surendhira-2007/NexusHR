package com.nexushr.controller;

import com.nexushr.entity.Employee;
import com.nexushr.service.EmployeeService;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@Controller
public class ExcelExportController {

    private final EmployeeService employeeService;

    public ExcelExportController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/employees/export/excel")
    public void exportToExcel(HttpServletResponse response) throws IOException {

        response.setContentType(
                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");

        response.setHeader(
                "Content-Disposition",
                "attachment; filename=employees.xlsx");

        List<Employee> employees = employeeService.getAllEmployees();

        XSSFWorkbook workbook = new XSSFWorkbook();
        XSSFSheet sheet = workbook.createSheet("Employees");

        Row header = sheet.createRow(0);

        header.createCell(0).setCellValue("ID");
        header.createCell(1).setCellValue("Name");
        header.createCell(2).setCellValue("Email");
        header.createCell(3).setCellValue("Department");
        header.createCell(4).setCellValue("Salary");

        int rowNum = 1;

        for (Employee emp : employees) {

            Row row = sheet.createRow(rowNum++);

            row.createCell(0).setCellValue(emp.getId());

            row.createCell(1).setCellValue(emp.getName());

            row.createCell(2).setCellValue(emp.getEmail());

            row.createCell(3).setCellValue(emp.getDepartment());

            row.createCell(4).setCellValue(emp.getSalary());
        }

        workbook.write(response.getOutputStream());

        workbook.close();
    }
}