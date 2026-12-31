package support;

public class GeneralSupportHandler extends SupportHandler {

    @Override
    protected boolean canHandle(Ticket ticket) {
        IssueType type = ticket.getIssueType();
        return type == IssueType.PASSWORD_RESET
            || type == IssueType.ACCOUNT_QUERY;
    }

    @Override
    protected String getTeamName() {
        return "General Support";
    }
}
