package com.projectexpense.projectexpense.controller;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

import com.projectexpense.projectexpense.dto.ExpenseDto;
import com.projectexpense.projectexpense.dto.MonthlySummaryResponseDto;
import com.projectexpense.projectexpense.model.Expense;
import com.projectexpense.projectexpense.model.User;
import com.projectexpense.projectexpense.repository.UserRepository;
import com.projectexpense.projectexpense.service.ExpenseService;
import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

    private final ExpenseService expenseService;
    private final UserRepository userRepository;

    public ExpenseController(ExpenseService expenseService, UserRepository userRepository) {
        this.expenseService = expenseService;
        this.userRepository = userRepository;
    }

    // ✅ CREATE
    @PostMapping
    public ResponseEntity<Expense> createExpense(@Valid @RequestBody ExpenseDto expenseDto) {
        User user = userRepository.findById(expenseDto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + expenseDto.getUserId()));

        Expense expense = new Expense();
        expense.setTitle(expenseDto.getTitle());
        expense.setAmount(expenseDto.getAmount());
        expense.setCategory(expenseDto.getCategory());
        expense.setDate(expenseDto.getDate());
        expense.setNote(expenseDto.getNote());
        expense.setUser(user);

        Expense savedExpense = expenseService.saveExpense(expense);
        return ResponseEntity.ok(savedExpense);
    }

    // ✅ UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Expense> updateExpense(@PathVariable Long id, @Valid @RequestBody ExpenseDto expenseDto) {
        Optional<Expense> existingExpenseOpt = expenseService.getExpenseById(id);

        if (existingExpenseOpt.isEmpty()) {
            return ResponseEntity.notFound().build(); // 404 if not found
        }

        Expense expense = existingExpenseOpt.get();
        expense.setTitle(expenseDto.getTitle());
        expense.setAmount(expenseDto.getAmount());
        expense.setCategory(expenseDto.getCategory());
        expense.setDate(expenseDto.getDate());
        expense.setNote(expenseDto.getNote());

        // Update user if provided
        if (expenseDto.getUserId() != null && !expenseDto.getUserId().equals(expense.getUser().getId())) {
            User user = userRepository.findById(expenseDto.getUserId())
                    .orElseThrow(() -> new RuntimeException("User not found with ID: " + expenseDto.getUserId()));
            expense.setUser(user);
        }

        Expense updatedExpense = expenseService.saveExpense(expense);
        return ResponseEntity.ok(updatedExpense);
    }

    // ✅ GET EXPENSES BY USER
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Expense>> getExpensesByUser(@PathVariable Long userId) {
        List<Expense> expenses = expenseService.getExpensesByUser(userId);
        if (expenses.isEmpty()) {
            return ResponseEntity.noContent().build(); // ✅ send 204 if empty
        }
        return ResponseEntity.ok(expenses);
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExpense(@PathVariable Long id) {
        Optional<Expense> existingExpense = expenseService.getExpenseById(id);
        if (existingExpense.isEmpty()) {
            return ResponseEntity.notFound().build(); // 404 if not found
        }

        expenseService.deleteExpense(id);
        return ResponseEntity.noContent().build(); // 204 No Content
    }

    // ✅ SUMMARY
    @GetMapping("/summary/{userId}")
    public ResponseEntity<List<MonthlySummaryResponseDto>> getUserExpenseSummary(@PathVariable Long userId) {
        List<MonthlySummaryResponseDto> summary = expenseService.getUserExpenseSummary(userId);
        if (summary.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(summary);
    }
    
 // GET a single expense by ID
    @GetMapping("/{id}")
    public ResponseEntity<Expense> getExpenseById(@PathVariable Long id) {
        Optional<Expense> expenseOpt = expenseService.getExpenseById(id);
        if (expenseOpt.isEmpty()) {
            return ResponseEntity.notFound().build(); // 404 if not found
        }
        return ResponseEntity.ok(expenseOpt.get());
    }

    @GetMapping("/user/{userId}/filter")
    public ResponseEntity<List<Expense>> getExpensesByDate(
            @PathVariable Long userId,
            @RequestParam String startDate,
            @RequestParam String endDate,
            @RequestParam(required = false) String category
    		) 
    
    {
        try {
            LocalDate start = LocalDate.parse(startDate);
            LocalDate end = LocalDate.parse(endDate);

            List<Expense> expenses;
            if (category != null && !category.isBlank()) {
                expenses = expenseService.getExpensesByUserAndDateAndCategory(userId, start, end, category);
            } else {
                expenses = expenseService.getExpensesByUserAndDate(userId, start, end);
            }

            if (expenses.isEmpty()) {
                return ResponseEntity.noContent().build();
            }

            return ResponseEntity.ok(expenses);

        } catch (DateTimeParseException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    

}
