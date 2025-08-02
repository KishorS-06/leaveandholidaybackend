package com.example.leaveplanner.controller;

import com.example.leaveplanner.model.Holiday;
import com.example.leaveplanner.service.HolidayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/holidays")
@CrossOrigin(origins = "http://localhost:5173")
public class HolidayController {

    @Autowired
    private HolidayService holidayService;

    // Get all holidays
    @GetMapping
    public List<Holiday> getAllHolidays() {
        return holidayService.getAllHolidays();
    }

    // Get upcoming holidays (for dashboard)
    @GetMapping("/upcoming")
    public List<Holiday> getUpcomingHolidays() {
        return holidayService.getUpcomingHolidays(LocalDate.now());
    }
}
