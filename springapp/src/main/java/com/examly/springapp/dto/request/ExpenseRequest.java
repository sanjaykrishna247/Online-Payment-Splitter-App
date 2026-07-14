package com.examly.springapp.dto.request;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Positive;

public class ExpenseRequest {

    @NotBlank(message = "Name cannot be blank")
    private String name;

    @Positive(message = "Amount must be positive")
    private double amount;

    @NotBlank(message = "Category cannot be blank")
    private String category;

    public ExpenseRequest() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
}
