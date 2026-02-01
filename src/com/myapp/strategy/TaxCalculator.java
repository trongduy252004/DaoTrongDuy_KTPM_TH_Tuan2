package com.myapp.strategy;

public class TaxCalculator {
    private TaxStrategy strategy;

    public void setStrategy(TaxStrategy strategy) { this.strategy = strategy; }

    public void printInvoice(double basePrice) {
        double tax = strategy.calculateTax(basePrice);
        System.out.println("Giá gốc: " + basePrice + " | Thuế: " + tax + " | Tổng: " + (basePrice + tax));
    }
}