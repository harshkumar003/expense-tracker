package com.harsh.expensetracker.service;

import com.harsh.expensetracker.dto.CategoryTotal;
import com.harsh.expensetracker.dto.MonthlySummaryResponse;
import com.harsh.expensetracker.model.Expense;
import com.harsh.expensetracker.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

@Service
public class SummaryService {

    private final ExpenseRepository expenseRepository;
    private final GeminiService geminiService;

    public SummaryService(ExpenseRepository expenseRepository, GeminiService geminiService) {
        this.expenseRepository = expenseRepository;
        this.geminiService = geminiService;
    }

    public MonthlySummaryResponse getMonthlySummary(int year, int month) {
        YearMonth ym = YearMonth.of(year, month);
        LocalDate start = ym.atDay(1);
        LocalDate end = ym.atEndOfMonth();

        Double total = expenseRepository.getTotalForPeriod(start, end);
        if (total == null) total = 0.0;

        List<CategoryTotal> categoryTotals = expenseRepository.getCategoryTotals(start, end);
        List<Expense> topExpenses = expenseRepository.getTopExpenses(start, end);

        String prompt = buildPrompt(ym.toString(), total, categoryTotals, topExpenses);
        String aiSummary = geminiService.generateSummary(prompt);

        return new MonthlySummaryResponse(ym.toString(), total, categoryTotals, topExpenses, aiSummary);
    }

    private String buildPrompt(String month, Double total, List<CategoryTotal> categoryTotals, List<Expense> topExpenses) {
        StringBuilder sb = new StringBuilder();
        sb.append("Here is my expense summary for ").append(month).append(":\n");
        sb.append("Total spent: Rs ").append(total).append("\n");
        sb.append("Category breakdown:\n");
        for (CategoryTotal ct : categoryTotals) {
            sb.append("- ").append(ct.getCategory()).append(": Rs ").append(ct.getTotal()).append("\n");
        }
        sb.append("Top expenses:\n");
        for (Expense e : topExpenses) {
            sb.append("- ").append(e.getDescription()).append(": Rs ").append(e.getAmount())
                    .append(" on ").append(e.getExpenseDate()).append("\n");
        }
        sb.append("\nWrite a short, friendly 2-3 sentence summary of my spending this month, ")
                .append("highlighting where most money went and any notable expenses.");
        return sb.toString();
    }
}