package com.example.exam.model;

import jakarta.persistence.*;

@Entity
public class CustomerSavings {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private Integer customerNumber;

    private String customerName;

    private Double customerDeposit;

    private Integer numberOfYears;

    private String savingsType; // "Savings-Deluxe" or "Savings-Regular"

    public CustomerSavings() {
    }

    // --- getters & setters ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getCustomerNumber() {
        return customerNumber;
    }

    public void setCustomerNumber(Integer customerNumber) {
        this.customerNumber = customerNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public Double getCustomerDeposit() {
        return customerDeposit;
    }

    public void setCustomerDeposit(Double customerDeposit) {
        this.customerDeposit = customerDeposit;
    }

    public Integer getNumberOfYears() {
        return numberOfYears;
    }

    public void setNumberOfYears(Integer numberOfYears) {
        this.numberOfYears = numberOfYears;
    }

    public String getSavingsType() {
        return savingsType;
    }

    public void setSavingsType(String savingsType) {
        this.savingsType = savingsType;
    }
}
