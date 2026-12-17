package checkout.withoutfacade;

import checkout.subsystem.InventoryService;
import checkout.subsystem.NotificationService;
import checkout.subsystem.OrderService;
import checkout.subsystem.PaymentService;

public class Main {
    public static void main(String[] args) {
        InventoryService inventory = new InventoryService();
        PaymentService payment = new PaymentService();
        OrderService order = new OrderService();
        NotificationService notification = new NotificationService();

        String userId = "U101";
        String productId = "P101";
        double amount = 1500;

        // The client must coordinate all the subsystems itself.
        if (!inventory.isAvailable(productId)) {
            System.out.println("Product out of stock");
            return;
        }

        if (!payment.processPayment(userId, amount)) {
            System.out.println("Payment failed");
            return;
        }

        inventory.reduceStock(productId);
        String orderId = order.createOrder(userId, productId);
        notification.sendConfirmation(userId, orderId);
    }
}
