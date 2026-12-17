public class StripeAdapter implements PaymentGateway {

    private final StripeAPI stripeAPI;

    public StripeAdapter(StripeAPI stripeAPI) {
        this.stripeAPI = stripeAPI;
    }

    @Override
    public void pay(double amount) {
        stripeAPI.makePayment(amount);
    }
}
