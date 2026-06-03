package com.networth.tracker.entity;

import jakarta.persistence.*;

@Entity
public class Liability {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String username;
    private String liabilityType;

    private String expenseName;

    private double amount;

    public Liability() {

    }

    public Liability(String liabilityType,
                     String expenseName,
                     double amount) {

        this.liabilityType = liabilityType;
        this.expenseName = expenseName;
        this.amount = amount;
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

    public String getLiabilityType() {
        return liabilityType;
    }

    public void setLiabilityType(String liabilityType) {
        this.liabilityType = liabilityType;
    }

    public String getExpenseName() {
        return expenseName;
    }

    public void setExpenseName(String expenseName) {
        this.expenseName = expenseName;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}