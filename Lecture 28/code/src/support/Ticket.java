package support;

public class Ticket {

    private final String id;
    private final String description;
    private final IssueType issueType;

    private String assignedTeam;

    public Ticket(String id, String description, IssueType issueType) {
        this.id = id;
        this.description = description;
        this.issueType = issueType;
    }

    public String getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public IssueType getIssueType() {
        return issueType;
    }

    public String getAssignedTeam() {
        return assignedTeam;
    }

    public void assignTo(String team) {
        this.assignedTeam = team;
    }
}
