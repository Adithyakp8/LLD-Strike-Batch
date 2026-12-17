package checkout.subsystem;

public class NotificationService {
    public void sendConfirmation(String userId, String orderId) {
        System.out.println("Order confirmation sent to " + userId
                + " for " + orderId);
    }
}
