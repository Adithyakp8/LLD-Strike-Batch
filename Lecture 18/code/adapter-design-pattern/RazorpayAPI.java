// Mock third-party SDK.
public class RazorpayAPI {

    public void processPayment(double amount) {
        System.out.println("Payment of Rs. " + amount
                + " processed using Razorpay");
    }
}
