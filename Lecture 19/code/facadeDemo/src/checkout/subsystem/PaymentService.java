package checkout.subsystem;

public class PaymentService {
    public boolean processPayment(String userId, double amount) {
        if (amount <= 0) {
            return false;
        }
        System.out.println("Payment processed for " + userId + ": Rs. " + amount);
        return true;
    }
}
