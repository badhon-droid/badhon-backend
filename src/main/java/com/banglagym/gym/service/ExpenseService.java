package com.banglagym.gym.service;

import com.banglagym.gym.model.Expense;
import com.banglagym.gym.repository.ExpenseRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;

    public ExpenseService(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    public List<Expense> list(Long gymId) {
        return expenseRepository.findByGymIdOrderByDateDesc(gymId);
    }

    public Expense create(Long gymId, Expense incoming) {
        if (incoming.getCategory() == null || incoming.getCategory().trim().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Expense category is required.");
        }
        incoming.setId(UUID.randomUUID().toString());
        incoming.setGymId(gymId);
        if (incoming.getDate() == null || incoming.getDate().isBlank()) {
            incoming.setDate(LocalDate.now().toString());
        }
        return expenseRepository.save(incoming);
    }

    public Expense update(Long gymId, String id, Expense incoming) {
        Expense existing = expenseRepository.findByIdAndGymId(id, gymId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Expense not found."));
        existing.setCategory(incoming.getCategory());
        existing.setAmount(incoming.getAmount());
        existing.setDate(incoming.getDate());
        existing.setNote(incoming.getNote());
        return expenseRepository.save(existing);
    }

    public void delete(Long gymId, String id) {
        Expense existing = expenseRepository.findByIdAndGymId(id, gymId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Expense not found."));
        expenseRepository.delete(existing);
    }
}
