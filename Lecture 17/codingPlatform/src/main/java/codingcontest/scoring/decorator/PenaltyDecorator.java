package main.java.codingcontest.scoring.decorator;

import main.java.codingcontest.model.Submission;
import main.java.codingcontest.model.Verdict;
import main.java.codingcontest.scoring.ScoringStrategy;

public class PenaltyDecorator extends ScoringDecorator {
    public PenaltyDecorator(ScoringStrategy scoringStrategy) {
        super(scoringStrategy);
    }

    @Override
    public int calculateScore(Submission submission) {
        int score = wrappedStrategy.calculateScore(submission);

        if (submission.getVerdict() == Verdict.ACCEPTED) {
            int penalty = submission.getPreviousFailedAttempts() * 10;

            if (penalty > 0) {
                System.out.println("Failed attempt penalty: -" + penalty);
            }

            score -= penalty;
        }

        return score;
    }
}
