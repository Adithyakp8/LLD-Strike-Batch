public class WhatsAppChannel implements NotificationChannel {
    @Override
    public void send(Recipient recipient, String message) {
        System.out.println("Sending WhatsApp message to: " + recipient.getPhone());
        System.out.println(message);
    }
}
