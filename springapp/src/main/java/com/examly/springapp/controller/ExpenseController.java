package com.examly.springapp.controller;

import com.examly.springapp.model.Expense; 
import com.examly.springapp.service.ExpenseService; 
import javax.validation.Valid; 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus; 
import org.springframework.http.ResponseEntity; 
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
public class ExpenseController {
    
    @Autowired 
    private ExpenseService expenseService; 

    @PostMapping("/expenses")
    public ResponseEntity<Expense> createExpense(@Valid @RequestBody Expense expense)
    { 
        Expense saved = expenseService.addExpense(expense);
        return new ResponseEntity<>(saved,HttpStatus.CREATED);
    }
    @GetMapping("/expenses")
    public ResponseEntity<List<Expense>> getAllExpense(@RequestParam(required=false)String category)
    { 
       List<Expense> expenses; 
       if(category!=null) expenses = expenseService.getExpensesByCategory(category); 
       else expenses = expenseService.getAllExpenses();
       return new ResponseEntity<>(expenses,HttpStatus.OK);
    } 
    @GetMapping("/expenses/{id}")
    public ResponseEntity<Expense> getExpenseById(@PathVariable Long id)
    { 
       Expense expense = expenseService.getExpenseById(id);
       if(expense==null) return new ResponseEntity<>(HttpStatus.NOT_FOUND);
       else return new ResponseEntity<>(expense,HttpStatus.OK);
    }  

    @PutMapping("/expenses/{id}")
    public ResponseEntity<Expense> updateExpense(@PathVariable Long id,@Valid @RequestBody Expense expense)
        { 
            Expense existing =  expenseService.getExpenseById(id);
            if(existing==null)
            { 
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }   

            existing.setName(expense.getName());
            existing.setAmount(expense.getAmount()); 
            existing.setCategory(expense.getCategory()); 
            Expense updated = expenseService.addExpense(existing);
            return new ResponseEntity<>(updated,HttpStatus.OK);

        }

    @DeleteMapping("/expenses/{id}")
    public ResponseEntity<Void> deleteExpense(@PathVariable Long id)
    {
        Expense existing = expenseService.getExpenseById(id);
        if(existing==null) return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        expenseService.deleteExpense(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
