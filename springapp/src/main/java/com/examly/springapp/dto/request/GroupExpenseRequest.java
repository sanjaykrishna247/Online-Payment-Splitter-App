package com.examly.springapp.dto.request;

import java.math.BigDecimal;
import java.util.List;

public class GroupExpenseRequest {

    private String name;
    private BigDecimal amount;
    private String payerEmail;
    private List<String> participantEmails;

    public GroupExpenseRequest() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public String getPayerEmail() { return payerEmail; }
    public void setPayerEmail(String payerEmail) { 
        this.payerEmail = payerEmail; 
    }

    public List<String> getParticipantEmails() { 
        return participantEmails; 
    }
    public void setParticipantEmails(List<String> participantEmails) {
        this.participantEmails = participantEmails;
    }
}