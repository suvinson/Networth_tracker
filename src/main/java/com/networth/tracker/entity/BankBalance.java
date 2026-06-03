package com.networth.tracker.entity;

import jakarta.persistence.*;

@Entity
public class BankBalance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private String bankName;
    private double balance;
    public BankBalance() {
    }

    public BankBalance(String bankName, double balance) {
        this.bankName = bankName;
        this.balance = balance;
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

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}