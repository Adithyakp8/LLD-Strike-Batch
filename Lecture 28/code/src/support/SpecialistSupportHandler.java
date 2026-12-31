package support;

public class SpecialistSupportHandler extends SupportHandler {

    @Override
    protected boolean canHandle(Ticket ticket) {
        IssueType type = ticket.getIssueType();
        return type == IssueType.SECURITY_INCIDENT
            || type == IssueType.DATA_LOSS;
    }

    @Override
    protected String getTeamName() {
        return "Specialist Support";
    }
}
