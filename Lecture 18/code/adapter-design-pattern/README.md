# Adapter Design Pattern

A simple Java example of the Object Adapter pattern, integrating two incompatible mock payment provider APIs through a common interface.

## Run

Open the project folder in IntelliJ IDEA, select a JDK, and run Main.java. Alternatively, from this directory:

```bash
javac *.java
java Main
```

## Expected output

```
Payment of Rs. 1000.0 processed using Razorpay
Payment of Rs. 2000.0 processed using Stripe
```

## Participants

- Target: PaymentGateway
- Client: CheckoutService
- Adaptees: RazorpayAPI and StripeAPI
- Adapters: RazorpayAdapter and StripeAdapter

Both API classes are mock implementations, not real payment SDKs. No dependencies, credentials or actual payment processing are involved. The double amount is used only to keep the demonstration simple; use integer minor units or BigDecimal in production money calculations.
