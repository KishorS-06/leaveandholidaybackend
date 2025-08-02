package com.example.leaveplanner.service;

import com.example.leaveplanner.controller.LeaveController.LeaveRequest;
import com.example.leaveplanner.model.Leave;
import com.example.leaveplanner.model.User;
import com.example.leaveplanner.repository.LeaveRepository;
import com.example.leaveplanner.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Service
public class LeaveService {

    @Autowired
    private LeaveRepository leaveRepository;

    @Autowired
    private UserRepository userRepository;

    public List<Leave> getAllLeaves() {
        return leaveRepository.findAll();
    }

    public List<Leave> getLeavesByUserName(String name) {
        return leaveRepository.findByUser_Name(name);
    }

    public void applyLeave(LeaveRequest request) {
        User user = userRepository.findByName(request.name)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Leave leave = new Leave();
        leave.setUser(user);
        leave.setType(request.type);
        leave.setReason(request.reason);
        leave.setStart(LocalDate.parse(request.start));
        leave.setEnd(LocalDate.parse(request.end));
        leave.setStatus("Pending");

        leaveRepository.save(leave);
    }

    public boolean updateStatus(Long id, String status, String adminName, String adminPassword) {
        if (!"admin".equals(adminName) || !"admin123".equals(adminPassword)) {
            return false;
        }

        Leave leave = leaveRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave not found"));

        leave.setStatus(status);
        leaveRepository.save(leave);
        return true;
    }

    public Map<String, Integer> getLeaveBalance(String name) {
        int total = 20; // default yearly leave limit
        int used = leaveRepository.countUsedLeaveDaysByUserName(name);
        int balance = Math.max(0, total - used);
        return Map.of("balance", balance);
    }

    public Map<String, Long> getPendingLeaveCount() {
        long count = leaveRepository.countByStatus("Pending");
        return Map.of("count", count);
    }
}
