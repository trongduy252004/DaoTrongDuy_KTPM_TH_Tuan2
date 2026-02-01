package com.myapp.state;

public class DeliveredState implements OrderState {
    public void handleAction(OrderContext context) {
        System.out.println("Trạng thái: ĐÃ GIAO. Đơn hàng hoàn tất, cảm ơn quý khách!");
    }
}