package com.myapp.state;

public class CanceledState implements OrderState {
    @Override
    public void handleAction(OrderContext context) {
        System.out.println("Trạng thái: ĐÃ HỦY. Đơn hàng này không thể xử lý tiếp.");
        // Ở trạng thái này đơn hàng kết thúc, không chuyển đi đâu nữa.
    }
}