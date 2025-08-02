package com.example.leaveplanner.service;

import com.example.leaveplanner.model.Holiday;
import com.example.leaveplanner.repository.HolidayRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class HolidayService {

    @Autowired
    private HolidayRepository holidayRepository;

    public List<Holiday> getAllHolidays() {
        return holidayRepository.findAll();
    }

    public List<Holiday> getUpcomingHolidays(LocalDate fromDate) {
        return holidayRepository.findByDateAfterOrderByDateAsc(fromDate);
    }
}
