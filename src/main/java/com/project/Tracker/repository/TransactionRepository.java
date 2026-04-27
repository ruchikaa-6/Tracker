package com.project.Tracker.repository;

import com.project.Tracker.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface TransactionRepository 
                 extends JpaRepository<Transaction, Long> {

    // Get only INCOME or only EXPENSE records
    List<Transaction> findByType(String type);

    // Add up all INCOME amounts
    @Query("SELECT COALESCE(SUM(t.amount), 0) " +
           "FROM Transaction t WHERE t.type = 'INCOME'")
    Double getTotalIncome();

    // Add up all EXPENSE amounts
    @Query("SELECT COALESCE(SUM(t.amount), 0) " +
           "FROM Transaction t WHERE t.type = 'EXPENSE'")
    Double getTotalExpense();
}