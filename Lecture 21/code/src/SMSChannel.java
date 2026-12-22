public class SMSChannel implements NotificationChannel {
    @Override
    public void send(Recipient recipient, String message) {
        System.out.println("Sending SMS to: " + recipient.getPhone());
        System.out.println(message);
    }
}
