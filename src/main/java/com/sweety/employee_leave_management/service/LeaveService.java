package com.sweety.employee_leave_management.service;

import com.sweety.employee_leave_management.entity.Leave;

import java.util.List;

public interface LeaveService {

    List<Leave> getAllLeaves();

    Leave saveLeave(Leave leave);

    void deleteLeave(Long id);

    List<Leave> getLeavesByEmployee(Long employeeId);

    Leave getLeaveById(Long id);

    Leave updateStatus(Long id, String status);
}
