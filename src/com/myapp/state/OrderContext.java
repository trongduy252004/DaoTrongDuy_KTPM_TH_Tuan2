package com.myapp.state;

public class OrderContext {
    private OrderState currentState;

    public OrderContext() {
        this.currentState = new NewOrderState(); // Khởi tạo mặc định
    }

    public void setState(OrderState state) {
        this.currentState = state;
    }

    public void apply() {
        currentState.handleAction(this);
    }
}