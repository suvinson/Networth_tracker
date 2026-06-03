package com.networth.tracker.entity;

import jakarta.persistence.*;

@Entity
public class Goals {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String username;
    private String goalName;

    private double amount;

    public Goals() {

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

    public String getGoalName() {
        return goalName;
    }

    public void setGoalName(String goalName) {
        this.goalName = goalName;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}