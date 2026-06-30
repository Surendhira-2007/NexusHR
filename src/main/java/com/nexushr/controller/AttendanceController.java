package com.nexushr.controller;

import com.nexushr.entity.Attendance;
import com.nexushr.service.AttendanceService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AttendanceController {

    private final AttendanceService attendanceService;

    public AttendanceController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    // Attendance Home Page
    @GetMapping("/attendance")
    public String attendanceHome(Model model) {
        model.addAttribute("attendanceList", attendanceService.getAllAttendance());
        return "attendance";
    }

    // Open Mark Attendance Form
    @GetMapping("/markAttendance")
    public String markAttendanceForm(Model model) {
        model.addAttribute("attendance", new Attendance());
        return "mark-attendance";
    }

    @PostMapping("/saveAttendance")
    @ResponseBody
    public String saveAttendance(@ModelAttribute Attendance attendance) {

        try {
            attendanceService.saveAttendance(attendance);
            return "Attendance Saved Successfully";
        } catch (Exception e) {
            e.printStackTrace();
            return e.getClass().getName() + " : " + e.getMessage();
        }
    }
    // Attendance Report
    @GetMapping("/attendanceReport")
    public String attendanceReport(Model model) {
        model.addAttribute("attendanceList", attendanceService.getAttendanceReport());
        return "attendance-report";
    }

    // Delete Attendance
    @GetMapping("/deleteAttendance/{id}")
    public String deleteAttendance(@PathVariable Long id) {
        attendanceService.deleteAttendance(id);
        return "redirect:/attendance";
    }
}