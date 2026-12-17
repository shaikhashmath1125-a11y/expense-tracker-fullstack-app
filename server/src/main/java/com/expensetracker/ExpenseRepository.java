package com.expensetracker;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

// REPOSITORY: Spring writes the SQL for you. You get save(), findAll(),
// deleteById() and more without writing any code in this interface.
public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    // Spring reads the method name and builds:
    //   SELECT * FROM expenses ORDER BY date DESC, id DESC
    List<Expense> findAllByOrderByDateDescIdDesc();
}
