package com.harsh.expensetracker.controller;

import com.harsh.expensetracker.dto.MonthlySummaryResponse;
import com.harsh.expensetracker.service.SummaryService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/summary")
public class SummaryController {

    private final SummaryService summaryService;

    public SummaryController(SummaryService summaryService) {
        this.summaryService = summaryService;
    }

    @GetMapping("/{year}/{month}")
    public MonthlySummaryResponse getSummary(@PathVariable int year, @PathVariable int month) {
        return summaryService.getMonthlySummary(year, month);
    }
}