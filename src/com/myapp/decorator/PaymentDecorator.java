package com.myapp.decorator;

public abstract class PaymentDecorator implements Payment {
    protected Payment decorated;
    public PaymentDecorator(Payment p) { this.decorated = p; }
}