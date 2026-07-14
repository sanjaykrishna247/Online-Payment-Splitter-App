package com.examly.springapp.dto.request;

import java.math.BigDecimal;

public class SettleRequest {

    private Long payerId;
    private Long payeeId;
    private BigDecimal amount;
    private Long expenseSplitId;

    public SettleRequest() {}

    public Long getPayerId() { return payerId; }
    public void setPayerId(Long payerId) { this.payerId = payerId; }

    public Long getPayeeId() { return payeeId; }
    public void setPayeeId(Long payeeId) { this.payeeId = payeeId; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public Long getExpenseSplitId() { return expenseSplitId; }
    public void setExpenseSplitId(Long expenseSplitId) {
        this.expenseSplitId = expenseSplitId;
    }
}