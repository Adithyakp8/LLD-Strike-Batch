package main.java.codingcontest.scoring;

import main.java.codingcontest.model.Submission;
import main.java.codingcontest.model.Verdict;

public class DifficultyScoringStrategy implements ScoringStrategy {
    @Override
    public int calculateScore(Submission submission) {
        return submission.getVerdict() == Verdict.ACCEPTED
                ? submission.getProblem().getPoints() : 0;
    }
}
