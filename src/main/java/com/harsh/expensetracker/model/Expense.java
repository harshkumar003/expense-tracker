package com.harsh.expensetracker.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name="expenses")
public class Expense {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double amount;
    private String category;
    private String description;
    private LocalDate expenseDate;

    public Expense(){}

    public Expense(Double amount, String category, String description, LocalDate expenseDate){
        this.amount = amount;
        this.category = category;
        this.description = description;
        this.expenseDate = expenseDate;
    }

    public void setAmount(Double amount){
        this.amount = amount;
    }

    public void setCategory(String category){
        this.category = category;
    }

    public void setDescription(String description){
        this.description = description;
    }

    public void setExpenseDate(LocalDate expenseDate){
        this.expenseDate = expenseDate;
    }

    public Long getId(){
        return id;
    }

    public Double getAmount(){
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription(){
        return description;
    }

    public LocalDate getExpenseDate() {
        return expenseDate;
    }
}
