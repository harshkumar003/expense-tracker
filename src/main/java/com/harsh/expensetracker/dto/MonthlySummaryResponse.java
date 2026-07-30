package com.harsh.expensetracker.dto;

import com.harsh.expensetracker.model.Expense;
import java.util.List;

public class MonthlySummaryResponse {

    private String month;
    private Double totalSpent;
    private List<CategoryTotal> categoryTotals;
    private List<Expense> topExpenses;
    private String aiSummary;

    public MonthlySummaryResponse(String month, Double totalSpent,
                                  List<CategoryTotal> categoryTotals,
                                  List<Expense> topExpenses, String aiSummary) {
        this.month = month;
        this.totalSpent = totalSpent;
        this.categoryTotals = categoryTotals;
        this.topExpenses = topExpenses;
        this.aiSummary = aiSummary;
    }

    // Alt+Insert → Getter → select all 5 fields

    public String getMonth() {
        return month;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public Double getTotalSpent() {
        return totalSpent;
    }

    public void setTotalSpent(Double totalSpent) {
        this.totalSpent = totalSpent;
    }

    public List<CategoryTotal> getCategoryTotals() {
        return categoryTotals;
    }

    public void setCategoryTotals(List<CategoryTotal> categoryTotals) {
        this.categoryTotals = categoryTotals;
    }

    public List<Expense> getTopExpenses() {
        return topExpenses;
    }

    public void setTopExpenses(List<Expense> topExpenses) {
        this.topExpenses = topExpenses;
    }

    public String getAiSummary() {
        return aiSummary;
    }

    public void setAiSummary(String aiSummary) {
        this.aiSummary = aiSummary;
    }
}