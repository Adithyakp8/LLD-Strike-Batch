public class OrderConfirmationNotification extends Notification {
    private final String orderId;

    public OrderConfirmationNotification(NotificationChannel channel, String orderId) {
        super(channel);
        this.orderId = orderId;
    }

    @Override
    public void send(Recipient recipient) {
        String message = "Your order " + orderId + " has been confirmed successfully.";
        channel.send(recipient, message);
    }
}
