package support;

public class Main {

    public static void main(String[] args) {

        // Create handlers.
        SupportHandler level1 = new GeneralSupportHandler();
        SupportHandler level2 = new TechnicalSupportHandler();
        SupportHandler level3 = new SpecialistSupportHandler();

        // Construct the chain.
        level1.setNext(level2).setNext(level3);

        // Create support tickets.
        Ticket ticket1 = new Ticket(
            "T101",
            "Unable to reset my password",
            IssueType.PASSWORD_RESET
        );

        Ticket ticket2 = new Ticket(
            "T102",
            "Payment deducted but subscription not activated",
            IssueType.PAYMENT_FAILURE
        );

        Ticket ticket3 = new Ticket(
            "T103",
            "Unauthorized access detected in my account",
            IssueType.SECURITY_INCIDENT
        );

        Ticket ticket4 = new Ticket(
            "T104",
            "Uncategorized customer issue",
            IssueType.UNKNOWN
        );

        // Submit every ticket to the first handler.
        processTicket(level1, ticket1);
        processTicket(level1, ticket2);
        processTicket(level1, ticket3);
        processTicket(level1, ticket4);
    }

    private static void processTicket(SupportHandler handler, Ticket ticket) {
        System.out.println("\nTicket: " + ticket.getId());
        System.out.println(ticket.getDescription());

        boolean handled = handler.handle(ticket);

        if (handled) {
            System.out.println("Assigned to: " + ticket.getAssignedTeam());
        } else {
            System.out.println(
                "No suitable handler found. Manual review required."
            );
        }

        System.out.println("------------------------------");
    }
}
