package com.myapp.strategy;

public class LuxuryTax implements TaxStrategy {
    public double calculateTax(double price) { return price * 0.3; }
}