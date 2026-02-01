package com.myapp.state;

public class ProcessingState implements OrderState {
    public void handleAction(OrderContext context) {
        System.out.println("Trạng thái: ĐANG XỬ LÝ. Nhân viên đang đóng gói sản phẩm...");
        context.setState(new DeliveredState());
    }
}