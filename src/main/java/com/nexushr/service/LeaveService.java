package com.nexushr.service;

import com.nexushr.entity.LeaveRequest;
import com.nexushr.repository.LeaveRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LeaveService {

    private final LeaveRepository leaveRepository;

    public LeaveService(LeaveRepository leaveRepository) {
        this.leaveRepository = leaveRepository;
    }

    // Get all leave requests
    public List<LeaveRequest> getAllLeaves() {
        return leaveRepository.findAll();
    }

    // Save leave request
    public LeaveRequest saveLeave(LeaveRequest leaveRequest) {

        // Default status when applying
        if (leaveRequest.getStatus() == null || leaveRequest.getStatus().isEmpty()) {
            leaveRequest.setStatus("Pending");
        }

        return leaveRepository.save(leaveRequest);
    }

    // Delete leave
    public void deleteLeave(Long id) {
        leaveRepository.deleteById(id);
    }

    // Get leave by ID
    public LeaveRequest getLeaveById(Long id) {
        return leaveRepository.findById(id).orElse(null);
    }

    // Approve leave
    public void approveLeave(Long id) {

        LeaveRequest leave = getLeaveById(id);

        if (leave != null) {
            leave.setStatus("Approved");
            leaveRepository.save(leave);
        }
    }

    // Reject leave
    public void rejectLeave(Long id) {

        LeaveRequest leave = getLeaveById(id);

        if (leave != null) {
            leave.setStatus("Rejected");
            leaveRepository.save(leave);
        }
    }

    // Dashboard Statistics
    public long countByStatus(String status) {

        return leaveRepository.findAll()
                .stream()
                .filter(l -> status.equalsIgnoreCase(l.getStatus()))
                .count();
    }
}