package support;

public abstract class SupportHandler {

    private SupportHandler next;

    public SupportHandler setNext(SupportHandler next) {
        this.next = next;
        return next;
    }

    public final boolean handle(Ticket ticket) {
        System.out.println(
            getTeamName() + " received ticket: " + ticket.getId()
        );

        // Step 1: Check whether this handler can accept the ticket.
        if (canHandle(ticket)) {
            ticket.assignTo(getTeamName());
            System.out.println(getTeamName() + " accepted the ticket.");

            // call handling function of my child class.
            return true;
        }

        // Step 2: Forward the ticket to the next handler.
        if (next != null) {
            System.out.println(getTeamName() + " is escalating the ticket.");
            return next.handle(ticket);
        }

        // Step 3: End of the chain.
        return false;
    }

    protected abstract boolean canHandle(Ticket ticket);

    protected abstract String getTeamName();
}
