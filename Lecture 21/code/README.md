# Bridge Design Pattern

A Java 8-compatible multi-channel notification system.

## Run

From the project directory with JDK 8 or newer:

```bash
javac -d out src/*.java
java -cp out Main
```

In IntelliJ IDEA, open this folder, configure a JDK, mark `src` as Sources Root if necessary, and run `Main.main()`.

## Pattern roles

- Abstraction: Notification
- Refined abstractions: OrderConfirmationNotification, PaymentFailureNotification
- Implementor: NotificationChannel
- Concrete implementors: EmailChannel, SMSChannel, WhatsAppChannel
- Supporting model: Recipient

Notification owns a reference to NotificationChannel and delegates delivery to it. Notification types and delivery channels can be extended independently.

The example prints messages to the console; it does not send real emails, SMS or WhatsApp messages. There are no external dependencies.

## UML

```mermaid
classDiagram
    class Notification {
        <<abstract>>
        #NotificationChannel channel
        +send(Recipient recipient) void
    }
    class NotificationChannel {
        <<interface>>
        +send(Recipient recipient, String message) void
    }
    Notification --> NotificationChannel : delegates
    Notification <|-- OrderConfirmationNotification
    Notification <|-- PaymentFailureNotification
    NotificationChannel <|.. EmailChannel
    NotificationChannel <|.. SMSChannel
    NotificationChannel <|.. WhatsAppChannel
```
