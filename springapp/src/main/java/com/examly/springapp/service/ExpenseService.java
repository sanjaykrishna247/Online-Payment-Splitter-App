package com.examly.springapp.service;
import com.examly.springapp.model.Expense;
import com.examly.springapp.repository.ExpenseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List; 

@Service
public class ExpenseService {
    @Autowired
    private ExpenseRepository expenseRepository;

    public Expense addExpense(Expense expense)
    { 
       return expenseRepository.save(expense);
    }

    public List<Expense> getAllExpenses()
    { 
        return expenseRepository.findAll();
    }

    public Expense getExpenseById(Long id)
    { 
        return expenseRepository.findById(id).orElse(null);
    }

    public List<Expense> getExpensesByCategory(String category)
    {
        return expenseRepository.findByCategory(category);
    }

    public void deleteExpense(Long id)
    {
        expenseRepository.deleteById(id);
    }
}
