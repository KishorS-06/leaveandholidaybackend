package com.example.leaveplanner.repository;

import com.example.leaveplanner.model.Leave;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface LeaveRepository extends JpaRepository<Leave, Long> {

    List<Leave> findByUser_Name(String name);

    // Count pending leave requests
    long countByStatus(String status);

    // Count total leave days used by a user (Approved only)
    @Query("SELECT SUM(DATEDIFF(l.end, l.start) + 1) FROM Leave l WHERE l.user.name = :name AND l.status = 'Approved'")
    Integer countUsedLeaveDaysByUserName(@Param("name") String name);
}
