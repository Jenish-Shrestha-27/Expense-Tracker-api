package com.jenish.expensetracker;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense,Long> {
    @Query("SELECT SUM(e.amount) FROM Expense e WHERE e.status = 'ACTIVE'")
    Double getTotalExpenseAmount();
    @Query("SELECT e FROM Expense e WHERE e.status = 'ACTIVE'")
    Page<Expense> findActiveExpenses(Pageable pageable);
    @Query("""
SELECT e FROM Expense e WHERE e.id = :id AND e.status = 'ACTIVE'
""")
    Optional<Expense> findActiveById(Long id);
}
