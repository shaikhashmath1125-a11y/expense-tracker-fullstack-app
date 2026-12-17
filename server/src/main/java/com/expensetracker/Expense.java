package com.expensetracker;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

// ENTITY: one object of this class = one row in the SQL table "expenses".
// Spring creates the table for you. The SQL it runs is roughly:
//   CREATE TABLE expenses (id BIGINT AUTO_INCREMENT PRIMARY KEY,
//     title VARCHAR(255), amount DOUBLE, category VARCHAR(255), date DATE);
@Entity
@Table(name = "expenses")
public class Expense {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // the database makes the id
    private Long id;

    @NotBlank(message = "Title is required")
    private String title;

    @Positive(message = "Amount must be greater than 0")
    private double amount;

    @NotBlank(message = "Category is required")
    private String category;

    @NotNull(message = "Date is required")
    private LocalDate date;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
}
