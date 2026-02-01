package com.myapp.decorator;

public class DiscountDecorator extends PaymentDecorator {
    public DiscountDecorator(Payment p) { super(p); }
    public double getAmount(double a) {
        return decorated.getAmount(a) - 5.0; // Giảm giá 5đ
    }
}