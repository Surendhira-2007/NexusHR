
        package com.nexushr.controller;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import com.nexushr.entity.Employee;
import com.nexushr.service.EmployeeService;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class ReportController {

    private final EmployeeService employeeService;

    public ReportController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // ================= PDF Export =================

    @GetMapping("/employees/pdf")
    public void exportPdf(HttpServletResponse response) throws Exception {

        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition",
                "attachment; filename=Employees.pdf");

        Document document = new Document(PageSize.A4);

        PdfWriter.getInstance(document, response.getOutputStream());

        document.open();

        Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);

        Paragraph title = new Paragraph("NexusHR Employee Report", titleFont);

        title.setAlignment(Element.ALIGN_CENTER);

        document.add(title);

        document.add(new Paragraph(" "));

        PdfPTable table = new PdfPTable(5);

        table.setWidthPercentage(100);

        table.addCell("ID");
        table.addCell("Name");
        table.addCell("Email");
        table.addCell("Department");
        table.addCell("Salary");

        List<Employee> employees = employeeService.getAllEmployees();

        for (Employee e : employees) {

            table.addCell(String.valueOf(e.getId()));
            table.addCell(e.getName());
            table.addCell(e.getEmail());
            table.addCell(e.getDepartment());
            table.addCell(String.valueOf(e.getSalary()));
        }

        document.add(table);

        document.close();
    }

    // ================= Excel Export =================

    @GetMapping("/employees/excel")
    public void exportExcel(HttpServletResponse response) throws Exception {

        response.setContentType(
                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");

        response.setHeader("Content-Disposition",
                "attachment; filename=Employees.xlsx");

        XSSFWorkbook workbook = new XSSFWorkbook();

        XSSFSheet sheet = workbook.createSheet("Employees");

        int rowNum = 0;

        Row header = sheet.createRow(rowNum++);

        header.createCell(0).setCellValue("ID");
        header.createCell(1).setCellValue("Name");
        header.createCell(2).setCellValue("Email");
        header.createCell(3).setCellValue("Department");
        header.createCell(4).setCellValue("Salary");

        List<Employee> employees = employeeService.getAllEmployees();

        for (Employee e : employees) {

            Row row = sheet.createRow(rowNum++);

            row.createCell(0).setCellValue(e.getId());
            row.createCell(1).setCellValue(e.getName());
            row.createCell(2).setCellValue(e.getEmail());
            row.createCell(3).setCellValue(e.getDepartment());
            row.createCell(4).setCellValue(e.getSalary());
        }

        workbook.write(response.getOutputStream());

        workbook.close();
    }
}

