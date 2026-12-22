public class EmailChannel implements NotificationChannel {
    @Override
    public void send(Recipient recipient, String message) {
        System.out.println("Sending Email to: " + recipient.getEmail());
        System.out.println(message);
    }
}
