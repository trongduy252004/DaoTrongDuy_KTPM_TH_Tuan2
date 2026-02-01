package com.myapp.decorator;

public class BasePayment implements Payment {
    public double getAmount(double amount) { return amount; }
}