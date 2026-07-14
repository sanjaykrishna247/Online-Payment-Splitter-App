package com.examly.springapp.service;

import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.model.ExpenseSplit;
import com.examly.springapp.model.Payment;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.ExpenseSplitRepository;
import com.examly.springapp.repository.PaymentRepository;
import com.examly.springapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SettlementService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private ExpenseSplitRepository expenseSplitRepository;

    @Autowired
    private UserRepository userRepository;

    public Payment settleByExpenseSplitId(
            Long expenseSplitId, User payer) {

        // Step 1: Find the split record
        ExpenseSplit split = expenseSplitRepository
            .findById(expenseSplitId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Expense split not found: " + expenseSplitId));

        // Step 2: Check already settled (FR5.2)
        if (split.isSettled()) {
            throw new IllegalStateException(
                "This debt is already settled");
        }

        // Step 3: Check correct payer
        if (!split.getParticipant().getId().equals(payer.getId())) {
            throw new IllegalArgumentException(
                "You can only settle your own debts");
        }

        // Step 4: Get payee — who originally paid the expense
        // Need to get from expense via split
        Long expenseId = split.getExpense().getId();
        
        // Get payer_user_id from expenses table
        User payee = userRepository.findById(
            split.getExpense().getPayerUserId())
            .orElseThrow(() -> new ResourceNotFoundException(
                "Payee not found"));

        // Step 5: Mark split as settled (FR5.2)
        split.setSettled(true);
        expenseSplitRepository.save(split);

        // Step 6: Create payment record (FR5.3)
        Payment payment = new Payment();
        payment.setPayer(payer);
        payment.setPayee(payee);
        payment.setAmount(split.getAmountOwed());
        payment.setSettledAt(LocalDateTime.now());

        return paymentRepository.save(payment);
    }

    public List<Payment> getPaymentsForUser(User user) {
        return paymentRepository.findByPayerOrPayee(user, user);
    }
}