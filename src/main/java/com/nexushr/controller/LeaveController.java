package com.nexushr.controller;

import com.nexushr.entity.LeaveRequest;
import com.nexushr.service.LeaveService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class LeaveController {

    private final LeaveService leaveService;

    public LeaveController(LeaveService leaveService) {
        this.leaveService = leaveService;
    }

    // Display all leave requests
    @GetMapping("/leave")
    public String leavePage(Model model) {

        model.addAttribute("leaveRequest", new LeaveRequest());
        model.addAttribute("leaves", leaveService.getAllLeaves());

        return "leave";
    }

    // Apply Leave
    @PostMapping("/saveLeave")
    public String saveLeave(@ModelAttribute LeaveRequest leaveRequest) {

        leaveService.saveLeave(leaveRequest);

        return "redirect:/leave";
    }

    // Approve Leave
    @GetMapping("/approveLeave/{id}")
    public String approveLeave(@PathVariable Long id) {

        leaveService.approveLeave(id);

        return "redirect:/leave";
    }

    // Reject Leave
    @GetMapping("/rejectLeave/{id}")
    public String rejectLeave(@PathVariable Long id) {

        leaveService.rejectLeave(id);

        return "redirect:/leave";
    }

    // Delete Leave
    @GetMapping("/deleteLeave/{id}")
    public String deleteLeave(@PathVariable Long id) {

        leaveService.deleteLeave(id);

        return "redirect:/leave";
    }
}