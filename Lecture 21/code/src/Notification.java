public abstract class Notification {
    // Bridge: the abstraction delegates delivery to an independent implementor.
    protected final NotificationChannel channel;

    public Notification(NotificationChannel channel) {
        this.channel = channel;
    }

    public abstract void send(Recipient recipient);
}
