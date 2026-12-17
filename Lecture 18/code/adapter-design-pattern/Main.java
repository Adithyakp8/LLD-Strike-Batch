public class Main {

    public static void main(String[] args) {

        PaymentGateway razorpay =
                new RazorpayAdapter(new RazorpayAPI());

        PaymentGateway stripe =
                new StripeAdapter(new StripeAPI());

        CheckoutService checkout1 =
                new CheckoutService(razorpay);

        checkout1.checkout(1000);

        CheckoutService checkout2 =
                new CheckoutService(stripe);

        checkout2.checkout(2000);
    }
}
