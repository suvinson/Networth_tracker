package com.networth.tracker.entity;

import jakarta.persistence.*;

@Entity
public class Salary {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
     private String username;
    private double amount;

    public Salary() {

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

    public void setId(Long id) {
        this.id = id;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}