package com.myapp.state;

public interface OrderState {
    void handleAction(OrderContext context);
}