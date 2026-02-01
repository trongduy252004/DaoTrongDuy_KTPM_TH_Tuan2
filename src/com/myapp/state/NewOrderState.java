package com.myapp.state;

public class NewOrderState implements OrderState {
    public void handleAction(OrderContext context) {
        System.out.println("Trạng thái: MỚI TẠO. Hệ thống đang kiểm tra kho hàng...");
        context.setState(new ProcessingState()); // Chuyển sang bước tiếp theo
    }
}