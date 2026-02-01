package com.myapp.strategy;

public class ConsumptionTax implements TaxStrategy {
    @Override
    public double calculateTax(double price) {
        // Giả sử thuế tiêu thụ thông thường là 5%
        return price * 0.05;
    }
}