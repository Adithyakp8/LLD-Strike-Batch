package support;

public class BillingDemo {

    public static void main(String[] args) {
        SupportHandler level1 = new GeneralSupportHandler();
        SupportHandler billing = new BillingSupportHandler();
        SupportHandler level2 = new TechnicalSupportHandler();
        SupportHandler level3 = new SpecialistSupportHandler();

        // Add billing without modifying the original handler classes.
        level1.setNext(billing).setNext(level2).setNext(level3);

        Ticket ticket = new Ticket(
            "T105",
            "Payment failed",
            IssueType.PAYMENT_FAILURE
        );

        if (level1.handle(ticket)) {
            System.out.println("Assigned to: " + ticket.getAssignedTeam());
        } else {
            System.out.println("Manual review required.");
        }
    }
}
