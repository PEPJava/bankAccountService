package com.example.revature;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

@Service ("accountService")
public class AccountService {
    private final  InterestCalculator interestCalculator;
    private final TransactionService transactionService;
    private double accountBalance;

    @Autowired
    public AccountService (InterestCalculator interestCalculator, TransactionService transactionService) {
        this.interestCalculator = interestCalculator;
        this.transactionService = transactionService;
    }

    public double getAccountBalance() {
        return accountBalance;
    }

    public void setAccountBalance(double accountBalance) {
        this.accountBalance = accountBalance;
    }

    public void payBill(double amount) {
        this.accountBalance = transactionService.processTransaction(this.accountBalance, amount);
    }

    public void applyInterest(double rate, int time) {
        double interest = interestCalculator.calculateInterest(this.accountBalance, rate, time);
        this.accountBalance += interest;
    }
}
