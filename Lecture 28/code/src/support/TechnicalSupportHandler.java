package support;

public class TechnicalSupportHandler extends SupportHandler {

    @Override
    protected boolean canHandle(Ticket ticket) {
        IssueType type = ticket.getIssueType();
        return type == IssueType.PAYMENT_FAILURE
            || type == IssueType.APPLICATION_ERROR;
    }

    @Override
    protected String getTeamName() {
        return "Technical Support";
    }
}
