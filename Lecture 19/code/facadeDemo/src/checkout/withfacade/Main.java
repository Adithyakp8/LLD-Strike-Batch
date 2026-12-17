package checkout.withfacade;

import checkout.subsystem.InventoryService;
import checkout.subsystem.NotificationService;
import checkout.subsystem.OrderService;
import checkout.subsystem.PaymentService;

public class Main {
    public static void main(String[] args) {
        // Wire the subsystems once at application startup.
        CheckoutFacade checkout = new CheckoutFacade(
                new InventoryService(),
                new PaymentService(),
                new OrderService(),
                new NotificationService()
        );

        // The client only needs to know which operation to perform.
        checkout.placeOrder("U101", "P101", 1500);
    }
}
