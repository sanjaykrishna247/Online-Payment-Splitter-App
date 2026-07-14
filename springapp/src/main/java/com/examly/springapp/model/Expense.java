package com.examly.springapp.model;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.validation.constraints.NotBlank; 
import javax.validation.constraints.Positive;

@Entity
public class Expense {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id;

    @NotBlank
    private String name; 

    @Positive 
    private double amount; 

    @NotBlank 
    private String category;  

    private Long payerUserId;

    private Long groupId;

    public Expense(){} 
    public Expense(String name,double amount,String category)
    { 
        this.name = name; 
        this.amount = amount; 
        this.category = category;
    } 
    public Long getId(){
        return id;
    }
    public void setId(Long Id){
        this.id = id;
    } 
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }  
    public String getCategory(){
        return category;
    }
    public void setCategory(String category){
        this.category = category;
    }   

    public double getAmount() {return amount;} 
    public void setAmount(double amount){this.amount = amount;} 
    public Long getPayerUserId() { return payerUserId; }
    public void setPayerUserId(Long payerUserId) {
        this.payerUserId = payerUserId;
    }

    public Long getGroupId() { return groupId; }
    public void setGroupId(Long groupId) { this.groupId = groupId; }
}
