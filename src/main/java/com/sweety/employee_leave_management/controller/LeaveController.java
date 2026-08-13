package com.sweety.employee_leave_management.controller;

import com.sweety.employee_leave_management.entity.Leave;
import com.sweety.employee_leave_management.service.LeaveService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/leaves")
public class LeaveController {

    private final LeaveService leaveService;

    public LeaveController(LeaveService leaveService) {
        this.leaveService = leaveService;
        System.out.println("LeaveController Loaded");
    }

    // Get all leave requests
    @GetMapping
    public List<Leave> getAllLeaves() {
        return leaveService.getAllLeaves();
    }

    // Apply for leave
    @PostMapping
    public Leave saveLeave(@RequestBody Leave leave) {
        return leaveService.saveLeave(leave);
    }

    // Get leaves for a specific employee
    @GetMapping("/employee/{employeeId}")
    public List<Leave> getLeavesByEmployee(
            @PathVariable Long employeeId) {

        return leaveService.getLeavesByEmployee(employeeId);
    }

    // Get a single leave request
    @GetMapping("/{id}")
    public Leave getLeaveById(@PathVariable Long id) {
        return leaveService.getLeaveById(id);
    }

    // Update complete leave request
    @PutMapping("/{id}")
    public Leave updateLeave(
            @PathVariable Long id,
            @RequestBody Leave leave) {

        leave.setId(id);
        return leaveService.saveLeave(leave);
    }

    // Approve or reject leave
    @PutMapping("/{id}/status")
    public Leave updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        return leaveService.updateStatus(id, status);
    }

    // Delete leave request
    @DeleteMapping("/{id}")
    public void deleteLeave(@PathVariable Long id) {
        leaveService.deleteLeave(id);
    }
}

