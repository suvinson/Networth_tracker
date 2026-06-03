package com.networth.tracker.entity;

import jakarta.persistence.*;

@Entity
public class Investment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String username;
    private String investmentType;

    private double investedAmount;

    private double currentValue;

    public Investment() {

    }

    public Investment(String investmentType,
                      double investedAmount,
                      double currentValue) {

        this.investmentType = investmentType;
        this.investedAmount = investedAmount;
        this.currentValue = currentValue;
    }
    public String getUsername() {
    return username;
}

public void setUsername(String username) {
    this.username = username;
}
    public Long getId() {
        return id;
    }

    public String getInvestmentType() {
        return investmentType;
    }

    public void setInvestmentType(String investmentType) {
        this.investmentType = investmentType;
    }

    public double getInvestedAmount() {
        return investedAmount;
    }

    public void setInvestedAmount(double investedAmount) {
        this.investedAmount = investedAmount;
    }

    public double getCurrentValue() {
        return currentValue;
    }

    public void setCurrentValue(double currentValue) {
        this.currentValue = currentValue;
    }
}