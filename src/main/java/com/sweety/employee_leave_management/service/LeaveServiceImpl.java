package com.sweety.employee_leave_management.service;

import com.sweety.employee_leave_management.entity.Employee;
import com.sweety.employee_leave_management.entity.Leave;
import com.sweety.employee_leave_management.repository.LeaveRepository;
import org.springframework.stereotype.Service;

import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class LeaveServiceImpl implements LeaveService {

    private final LeaveRepository leaveRepository;
    private final EmployeeService employeeService;

    public LeaveServiceImpl(
            LeaveRepository leaveRepository,
            EmployeeService employeeService) {

        this.leaveRepository = leaveRepository;
        this.employeeService = employeeService;
    }

    @Override
    public List<Leave> getAllLeaves() {
        return leaveRepository.findAll();
    }

    @Override
    public Leave saveLeave(Leave leave) {

        if (leave.getStartDate() == null || leave.getEndDate() == null) {
            throw new RuntimeException("Start date and end date are required");
        }

        if (leave.getEndDate().isBefore(leave.getStartDate())) {
            throw new RuntimeException("End date cannot be before start date");
        }

        Employee employee =
                employeeService.getEmployeeById(leave.getEmployeeId());

        if (employee == null) {
            throw new RuntimeException("Employee not found");
        }

        long days = ChronoUnit.DAYS.between(
                leave.getStartDate(),
                leave.getEndDate()
        ) + 1;

        if (days > employee.getLeaveBalance()) {
            throw new RuntimeException(
                    "Insufficient leave balance. Available: "
                            + employee.getLeaveBalance()
                            + " days"
            );
        }

        if (leave.getStatus() == null || leave.getStatus().isBlank()) {
            leave.setStatus("PENDING");
        }

        return leaveRepository.save(leave);
    }

    @Override
    public void deleteLeave(Long id) {
        leaveRepository.deleteById(id);
    }

    @Override
    public List<Leave> getLeavesByEmployee(Long employeeId) {
        return leaveRepository.findByEmployeeId(employeeId);
    }

    @Override
    public Leave getLeaveById(Long id) {
        return leaveRepository.findById(id).orElse(null);
    }

    @Override
    public Leave updateStatus(Long id, String status) {

        Leave leave = leaveRepository.findById(id).orElse(null);

        if (leave == null) {
            return null;
        }

        // Only deduct balance when approving a PENDING leave
        if ("APPROVED".equalsIgnoreCase(status)
                && !"APPROVED".equalsIgnoreCase(leave.getStatus())) {

            Employee employee =
                    employeeService.getEmployeeById(leave.getEmployeeId());

            if (employee != null) {

                long days = ChronoUnit.DAYS.between(
                        leave.getStartDate(),
                        leave.getEndDate()
                ) + 1;

                if (employee.getLeaveBalance() < days) {
                    throw new RuntimeException(
                            "Insufficient leave balance"
                    );
                }

                employee.setLeaveBalance(
                        employee.getLeaveBalance() - (int) days
                );

                employeeService.saveEmployee(employee);
            }
        }

        leave.setStatus(status.toUpperCase());

        return leaveRepository.save(leave);
    }
}

