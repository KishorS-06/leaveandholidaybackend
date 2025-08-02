package com.example.leaveplanner.repository;

import com.example.leaveplanner.model.Holiday;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface HolidayRepository extends JpaRepository<Holiday, Long> {

    // Get upcoming holidays after a certain date
    List<Holiday> findByDateAfterOrderByDateAsc(LocalDate date);
}
