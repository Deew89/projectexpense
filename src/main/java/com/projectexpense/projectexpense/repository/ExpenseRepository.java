package com.projectexpense.projectexpense.repository;

import com.projectexpense.projectexpense.dto.MonthlySummaryResponseDto;
import com.projectexpense.projectexpense.model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;   // ✅ this is needed

import java.time.LocalDate;
import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    List<Expense> findByUserId(Long userId);

    @Query("SELECT e.category, SUM(e.amount) " +
           "FROM Expense e " +
           "WHERE e.user.id = :userId " +
           "AND FUNCTION('MONTH', e.date) = :month " +
           "AND FUNCTION('YEAR', e.date) = :year " +
           "GROUP BY e.category")
    List<Object[]> getMonthlySummaryByCategory(
            @Param("userId") Long userId,
            @Param("month") int month,
            @Param("year") int year);
    
    @Query("SELECT new com.projectexpense.projectexpense.dto.MonthlySummaryResponseDto(e.category, SUM(e.amount)) " +
    	       "FROM Expense e WHERE e.user.id = :userId GROUP BY e.category")
    	List<MonthlySummaryResponseDto> getUserExpenseSummary(Long userId);
    
    
  

        List<Expense> findByUserIdAndDateBetween(Long userId, LocalDate start, LocalDate end);

        List<Expense> findByUserIdAndDateBetweenAndCategory(Long userId, LocalDate start, LocalDate end, String category);
    }



