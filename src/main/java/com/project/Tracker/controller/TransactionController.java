package com.project.Tracker.controller;

import com.project.Tracker.model.Transaction;
import com.project.Tracker.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;

@Controller
public class TransactionController {

    @Autowired
    private TransactionService service;

    // Dashboard
    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("transactions", service.getAllTransactions());
        model.addAttribute("totalIncome", service.getTotalIncome());
        model.addAttribute("totalExpense", service.getTotalExpense());
        model.addAttribute("balance", service.getBalance());
        return "index";
    }

    // Show add form
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("transaction", new Transaction());
        return "add";
    }

    // Save transaction
    @PostMapping("/save")
    public String saveTransaction(@ModelAttribute Transaction transaction) {
        service.saveTransaction(transaction);
        return "redirect:/";
    }

    // Show edit form
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("transaction", service.getById(id));
        return "edit";
    }

    // Update transaction
    @PostMapping("/update/{id}")
    public String updateTransaction(@PathVariable Long id,
                                    @ModelAttribute Transaction transaction) {
        transaction.setId(id);
        service.saveTransaction(transaction);
        return "redirect:/";
    }

    // Delete transaction
    @GetMapping("/delete/{id}")
    public String deleteTransaction(@PathVariable Long id) {
        service.deleteTransaction(id);
        return "redirect:/";
    }

    // Filter by type
    @GetMapping("/filter")
    public String filterTransactions(@RequestParam String type, Model model) {
        model.addAttribute("transactions", service.getByType(type));
        model.addAttribute("totalIncome", service.getTotalIncome());
        model.addAttribute("totalExpense", service.getTotalExpense());
        model.addAttribute("balance", service.getBalance());
        return "index";
    }

    // Reports page with graphs
    @GetMapping("/reports")
    public String reports(Model model) {

        List<Transaction> all = service.getAllTransactions();

        // Totals for summary cards
        model.addAttribute("totalIncome", service.getTotalIncome());
        model.addAttribute("totalExpense", service.getTotalExpense());
        model.addAttribute("balance", service.getBalance());

        // Category wise expense for doughnut/pie chart
        // Example result: {Food=5000, Rent=10000}
        Map<String, Double> categoryMap = new LinkedHashMap<>();
        for (Transaction t : all) {
            if (t.getType().equals("EXPENSE")) {
                categoryMap.merge(
                    t.getCategory(),
                    t.getAmount(),
                    Double::sum
                );
            }
        }
        model.addAttribute("categoryKeys", categoryMap.keySet());
        model.addAttribute("categoryValues", categoryMap.values());

        // Monthly income and expense for bar/line chart
        // Example: {JAN 2024=60000, FEB 2024=55000}
        Map<String, Double> monthlyIncome  = new LinkedHashMap<>();
        Map<String, Double> monthlyExpense = new LinkedHashMap<>();

        for (Transaction t : all) {
            // Convert date to "JAN 2024" format
            String month = t.getDate().getMonth()
                            .toString().substring(0, 3)
                           + " " + t.getDate().getYear();

            if (t.getType().equals("INCOME")) {
                monthlyIncome.merge(month, t.getAmount(), Double::sum);
            } else {
                monthlyExpense.merge(month, t.getAmount(), Double::sum);
            }
        }

        model.addAttribute("monthlyLabels",
            monthlyIncome.keySet().isEmpty()
                ? monthlyExpense.keySet()
                : monthlyIncome.keySet());
        model.addAttribute("monthlyIncome",  monthlyIncome.values());
        model.addAttribute("monthlyExpense", monthlyExpense.values());

        return "reports";
    }
}