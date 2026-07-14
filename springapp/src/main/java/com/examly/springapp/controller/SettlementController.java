package com.examly.springapp.controller;

import com.examly.springapp.dto.request.SettleRequest;
import com.examly.springapp.model.Payment;
import com.examly.springapp.model.User;
import com.examly.springapp.service.SettlementService;
import com.examly.springapp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api")
public class SettlementController {

    @Autowired
    private SettlementService settlementService;

    @Autowired
    private UserService userService;

    @PostMapping("/settle")
    public ResponseEntity<Payment> settle(
            @Valid @RequestBody SettleRequest request,
            Authentication authentication) {

        // Payer = logged in user from JWT (not from request body)
        User payer = userService.getByEmail(
            authentication.getName());

        Payment payment = settlementService.settleByExpenseSplitId(
            request.getExpenseSplitId(),
            payer
        );

        return new ResponseEntity<>(payment, HttpStatus.CREATED);
    }

    @GetMapping("/payments")
    public ResponseEntity<List<Payment>> getPaymentHistory(
            Authentication authentication) {
        User user = userService.getByEmail(authentication.getName());
        return ResponseEntity.ok(
            settlementService.getPaymentsForUser(user));
    }
}