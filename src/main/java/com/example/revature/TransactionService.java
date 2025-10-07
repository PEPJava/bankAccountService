package com.example.revature;

import org.springframework.stereotype.Service;

@Service
public class TransactionService {
    public double processTransaction(double balance, double amount) {
        if (balance < amount) {
            throw new IllegalArgumentException("Insufficient funds for transaction");
        }
        return balance - amount; 

    }
}