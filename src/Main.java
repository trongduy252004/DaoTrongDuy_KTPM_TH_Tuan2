import com.myapp.singleton_factory.*;
import com.myapp.state.*;
import com.myapp.strategy.*;
import com.myapp.decorator.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- 1. SINGLETON & FACTORY ---");
        System.out.println("Config: " + DatabaseConfig.getInstance().getConnectionString());
        ConnectionFactory.getConnection("mysql").open();

        System.out.println("\n--- 2. STATE (ĐƠN HÀNG) ---");
        OrderContext order = new OrderContext();
        order.apply(); // Chuyển trạng thái lần 1
        order.apply(); // Chuyển trạng thái lần 2

        System.out.println("\n--- 3. STRATEGY (THUẾ) ---");
        TaxCalculator calculator = new TaxCalculator();
        calculator.setStrategy(new LuxuryTax());
        calculator.printInvoice(1000);

        System.out.println("\n--- 4. DECORATOR (THANH TOÁN) ---");
        Payment payment = new DiscountDecorator(new ProcessingFeeDecorator(new BasePayment()));
        System.out.println("Số tiền cuối sau khi cộng phí và trừ giảm giá: " + payment.getAmount(100));
    }
}