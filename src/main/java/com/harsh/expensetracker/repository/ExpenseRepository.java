package com.harsh.expensetracker.repository;

import com.harsh.expensetracker.dto.CategoryTotal;
import com.harsh.expensetracker.model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    // Query 1: total spend in a date range
    @Query(value = "SELECT SUM(amount) FROM expenses WHERE expense_date BETWEEN :start AND :end",
            nativeQuery = true)
    Double getTotalForPeriod(@Param("start") LocalDate start, @Param("end") LocalDate end);

    // Query 2: category-wise totals, biggest first
    @Query(value = "SELECT category, SUM(amount) AS total FROM expenses " +
            "WHERE expense_date BETWEEN :start AND :end " +
            "GROUP BY category ORDER BY total DESC",
            nativeQuery = true)
    List<CategoryTotal> getCategoryTotals(@Param("start") LocalDate start, @Param("end") LocalDate end);

    // Query 3: top 3 single expenses in range
    @Query(value = "SELECT * FROM expenses WHERE expense_date BETWEEN :start AND :end " +
            "ORDER BY amount DESC LIMIT 3",
            nativeQuery = true)
    List<Expense> getTopExpenses(@Param("start") LocalDate start, @Param("end") LocalDate end);
}