package checkout.subsystem;

public class OrderService {
    private int nextOrderId = 1;

    public String createOrder(String userId, String productId) {
        String orderId = "ORD-" + nextOrderId++;
        System.out.println("Order created: " + orderId
                + " for " + userId + " (" + productId + ")");
        return orderId;
    }
}
