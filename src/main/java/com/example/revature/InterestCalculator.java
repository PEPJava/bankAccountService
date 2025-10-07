package com.example.revature;

import org.springframework.stereotype.Service;

@Service
public class InterestCalculator {

    public double calculateInterest(double principal, double rate, int time) {
        return (principal * rate * time) / 100;
    }
}
