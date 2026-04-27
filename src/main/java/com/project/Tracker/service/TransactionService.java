package com.project.Tracker.service;

import com.project.Tracker.model.Transaction;
import com.project.Tracker.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository repository;

    // Get all transactions
    public List<Transaction> getAllTransactions() {
        return repository.findAll();
    }

    // Get only income or only expense
    public List<Transaction> getByType(String type) {
        return repository.findByType(type);
    }

    // Save new or update existing
    public void saveTransaction(Transaction transaction) {
        repository.save(transaction);
    }

    // Get one by id
    public Transaction getById(Long id) {
        return repository.findById(id).orElseThrow();
    }

    // Delete by id
    public void deleteTransaction(Long id) {
        repository.deleteById(id);
    }

    // Get total income
    public Double getTotalIncome() {
        return repository.getTotalIncome();
    }

    // Get total expense
    public Double getTotalExpense() {
        return repository.getTotalExpense();
    }

    // Balance = income - expense
    public Double getBalance() {
        return getTotalIncome() - getTotalExpense();
    }
}