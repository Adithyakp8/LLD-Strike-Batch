public class PaymentFailureNotification extends Notification {
    private final String transactionId;

    public PaymentFailureNotification(NotificationChannel channel, String transactionId) {
        super(channel);
        this.transactionId = transactionId;
    }

    @Override
    public void send(Recipient recipient) {
        String message = "Payment failed for transaction " + transactionId + ". Please try again.";
        channel.send(recipient, message);
    }
}
