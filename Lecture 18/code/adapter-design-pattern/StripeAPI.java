// Mock third-party SDK.
public class StripeAPI {

    public void makePayment(double amount) {
        System.out.println("Payment of Rs. " + amount
                + " processed using Stripe");
    }
}
