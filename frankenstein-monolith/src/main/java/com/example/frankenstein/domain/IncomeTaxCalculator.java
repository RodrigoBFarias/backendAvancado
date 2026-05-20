package com.example.frankenstein.domain;

import org.springframework.stereotype.Component;

@Component
public class IncomeTaxCalculator {

    public double calculateNetIncome(double annualIncome) {
        if (annualIncome > 50000) {
            return annualIncome * 0.85;
        }
        return annualIncome * 0.93;
    }
}
