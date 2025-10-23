package com.projectexpense.projectexpense.service;

import com.projectexpense.projectexpense.dto.MonthlySummaryResponseDto;
import com.projectexpense.projectexpense.model.Expense;
import com.projectexpense.projectexpense.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;

    public ExpenseService(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    // ✅ Create or update expense
    public Expense saveExpense(Expense expense) {
        return expenseRepository.save(expense);
    }

    // ✅ Fetch all expenses for a given user
    public List<Expense> getExpensesByUser(Long userId) {
        return expenseRepository.findByUserId(userId);
    }

    // ✅ Fetch single expense
    public Optional<Expense> getExpenseById(Long id) {
        return expenseRepository.findById(id);
    }

    // ✅ Delete expense
    public void deleteExpense(Long id) {
        expenseRepository.deleteById(id);
    }

    // ✅ Filter by date range
    public List<Expense> getExpensesByUserAndDate(Long userId, LocalDate start, LocalDate end) {
        return expenseRepository.findByUserIdAndDateBetween(userId, start, end);
    }

    // ✅ Filter by date range + category
    public List<Expense> getExpensesByUserAndDateAndCategory(Long userId, LocalDate start, LocalDate end, String category) {
        return expenseRepository.findByUserIdAndDateBetweenAndCategory(userId, start, end, category);
    }

    // ✅ Summary
    public List<MonthlySummaryResponseDto> getUserExpenseSummary(Long userId) {
        return expenseRepository.getUserExpenseSummary(userId);
    }

    public List<MonthlySummaryResponseDto> getMonthlySummary(Long userId, int month, int year) {
        List<Object[]> results = expenseRepository.getMonthlySummaryByCategory(userId, month, year);
        return results.stream()
                .map(r -> new MonthlySummaryResponseDto(
                        (String) r[0],
                        r[1] != null ? ((Number) r[1]).doubleValue() : 0.0))
                .collect(Collectors.toList());
    }
}
