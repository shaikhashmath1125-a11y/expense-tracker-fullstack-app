package com.expensetracker;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

// CONTROLLER: connects URLs to Java methods. React calls these URLs with fetch().
@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

    private final ExpenseRepository repo;

    // Spring passes the repository in automatically (dependency injection).
    public ExpenseController(ExpenseRepository repo) {
        this.repo = repo;
    }

    // GET /api/expenses  ->  list all expenses (SQL SELECT)
    @GetMapping
    public List<Expense> getAll() {
        return repo.findAllByOrderByDateDescIdDesc();
    }

    // POST /api/expenses  ->  add one (SQL INSERT). @Valid checks the rules in Expense.
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Expense create(@Valid @RequestBody Expense expense) {
        expense.setId(null); // always let the database choose the id
        return repo.save(expense);
    }

    // DELETE /api/expenses/5  ->  remove expense 5 (SQL DELETE)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
