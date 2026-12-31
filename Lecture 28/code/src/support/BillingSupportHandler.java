package support;

public class BillingSupportHandler extends SupportHandler {

    @Override
    protected boolean canHandle(Ticket ticket) {
        return ticket.getIssueType() == IssueType.PAYMENT_FAILURE;
    }

    @Override
    protected String getTeamName() {
        return "Billing Support";
    }
}
