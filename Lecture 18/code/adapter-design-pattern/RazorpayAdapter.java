public class RazorpayAdapter implements PaymentGateway {

    private final RazorpayAPI razorpayAPI;

    public RazorpayAdapter(RazorpayAPI razorpayAPI) {
        this.razorpayAPI = razorpayAPI;
    }

    @Override
    public void pay(double amount) {
        razorpayAPI.processPayment(amount);
    }
}
