package com.myapp.decorator;

public class ProcessingFeeDecorator extends PaymentDecorator {
    public ProcessingFeeDecorator(Payment p) { super(p); }
    public double getAmount(double a) {
        return decorated.getAmount(a) + 2.0; // Phí xử lý 2đ
    }
}