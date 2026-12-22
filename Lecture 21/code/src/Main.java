public class Main {
    public static void main(String[] args) {
        Recipient recipient = new Recipient("student@example.com", "9876543210");

        NotificationChannel email = new EmailChannel();
        NotificationChannel sms = new SMSChannel();

        Notification orderEmail = new OrderConfirmationNotification(email, "ORD101");
        Notification orderSMS = new OrderConfirmationNotification(sms, "ORD101");
        Notification paymentEmail = new PaymentFailureNotification(email, "TXN501");
        Notification paymentSMS = new PaymentFailureNotification(sms, "TXN501");

        orderEmail.send(recipient);
        System.out.println();
        orderSMS.send(recipient);
        System.out.println();
        paymentEmail.send(recipient);
        System.out.println();
        paymentSMS.send(recipient);

        // Adding a new channel requires no changes to existing notification types.
        System.out.println();
        Notification orderWhatsApp =
                new OrderConfirmationNotification(new WhatsAppChannel(), "ORD102");
        orderWhatsApp.send(recipient);
    }
}
