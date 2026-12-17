package checkout.withfacade;

import checkout.subsystem.InventoryService;
import checkout.subsystem.NotificationService;
import checkout.subsystem.OrderService;
import checkout.subsystem.PaymentService;

public class CheckoutFacade {
    private final InventoryService inventory;
    private final PaymentService payment;
    private final OrderService order;
    private final NotificationService notification;

    public CheckoutFacade(InventoryService inventory,
                          PaymentService payment,
                          OrderService order,
                          NotificationService notification) {
        this.inventory = inventory;
        this.payment = payment;
        this.order = order;
        this.notification = notification;
    }

    public void placeOrder(String userId, String productId, double amount) {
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
