package com.harsh.expensetracker.service;

import com.harsh.expensetracker.model.Expense;
import com.harsh.expensetracker.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;

    public ExpenseService(ExpenseRepository expenseRepository){
        this.expenseRepository = expenseRepository;
    }

    public Expense addExpense(Expense expense){
        return expenseRepository.save(expense);
    }

    public List<Expense> getAllExpenses(){
        return expenseRepository.findAll();
    }

    public Expense getExpenseById(Long id){
        return expenseRepository.findById(id).orElseThrow(()-> new RuntimeException("Expense not found with id: "+ id));
    }

    public void deleteExpense(Long id){
        expenseRepository.deleteById(id);
    }

    public Expense updateExpense(Long id, Expense newData){
        Expense oldData = getExpenseById(id);
        oldData.setAmount(newData.getAmount());
        oldData.setCategory(newData.getCategory());
        oldData.setDescription(newData.getDescription());
        oldData.setExpenseDate(newData.getExpenseDate());

        return expenseRepository.save(oldData);
    }

}
