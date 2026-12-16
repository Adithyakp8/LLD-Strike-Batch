package main.java.codingcontest.model;

public class Submission {
    private final Participant participant;
    private final Problem problem;
    private final Verdict verdict;
    private final int previousFailedAttempts;

    public Submission(Participant participant, Problem problem,
                      Verdict verdict, int previousFailedAttempts) {
        this.participant = participant;
        this.problem = problem;
        this.verdict = verdict;
        this.previousFailedAttempts = previousFailedAttempts;
    }

    public Participant getParticipant() {
        return participant;
    }

    public Problem getProblem() {
        return problem;
    }

    public Verdict getVerdict() {
        return verdict;
    }

    public int getPreviousFailedAttempts() {
        return previousFailedAttempts;
    }
}
