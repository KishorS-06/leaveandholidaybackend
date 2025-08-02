package com.example.leaveplanner.controller;

import com.example.leaveplanner.model.Leave;
import com.example.leaveplanner.service.LeaveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/leaves")
@CrossOrigin(origins = "http://localhost:5173")
public class LeaveController {

    @Autowired
    private LeaveService leaveService;

    // Get all leaves (admin)
    @GetMapping("/all")
    public List<Leave> getAllLeaves() {
        return leaveService.getAllLeaves();
    }

    // Get leave requests by user name
    @GetMapping("/my")
    public List<Leave> getMyLeaves(@RequestParam String name) {
        return leaveService.getLeavesByUserName(name);
    }

    // Apply for a new leave
    @PostMapping("/apply")
    public ResponseEntity<String> applyForLeave(@RequestBody LeaveRequest request) {
        try {
            leaveService.applyLeave(request);
            return ResponseEntity.ok("Leave applied successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }

    // Update leave status (admin only)
    @PutMapping("/update-status/{id}")
    public ResponseEntity<String> updateLeaveStatus(
            @PathVariable Long id,
            @RequestParam String status,
            @RequestParam String adminName,
            @RequestParam String adminPassword) {

        boolean updated = leaveService.updateStatus(id, status, adminName, adminPassword);
        if (!updated) {
            return ResponseEntity.status(403).body("Unauthorized: Only admin can update leave status");
        }
        return ResponseEntity.ok("Leave status updated to " + status);
    }

    // Get leave balance for a user
    @GetMapping("/balance")
    public Map<String, Integer> getLeaveBalance(@RequestParam String name) {
        return leaveService.getLeaveBalance(name);
    }

    // Get count of pending leave requests
    @GetMapping("/pending/count")
    public Map<String, Long> getPendingCount() {
        return leaveService.getPendingLeaveCount();
    }

    // DTO for Leave Application
    public static class LeaveRequest {
        public String name;
        public String type;
        public String reason;
        public String start;
        public String end;
    }
}
