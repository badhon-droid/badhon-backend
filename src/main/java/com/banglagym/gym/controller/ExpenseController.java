package com.banglagym.gym.controller;

import com.banglagym.gym.model.Expense;
import com.banglagym.gym.security.AuthUser;
import com.banglagym.gym.service.ExpenseService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @GetMapping
    public List<Expense> all(@AuthenticationPrincipal AuthUser user) {
        return expenseService.list(user.gymId());
    }

    @PostMapping
    public Expense create(@AuthenticationPrincipal AuthUser user, @RequestBody Expense expense) {
        return expenseService.create(user.gymId(), expense);
    }

    @PutMapping("/{id}")
    public Expense update(@AuthenticationPrincipal AuthUser user,
                          @PathVariable String id,
                          @RequestBody Expense expense) {
        return expenseService.update(user.gymId(), id, expense);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@AuthenticationPrincipal AuthUser user, @PathVariable String id) {
        expenseService.delete(user.gymId(), id);
        return ResponseEntity.ok().build();
    }
}
