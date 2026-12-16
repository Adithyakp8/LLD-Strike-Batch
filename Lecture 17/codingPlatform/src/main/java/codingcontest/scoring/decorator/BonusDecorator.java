package main.java.codingcontest.scoring.decorator;

import main.java.codingcontest.model.Submission;
import main.java.codingcontest.model.Verdict;
import main.java.codingcontest.scoring.ScoringStrategy;

public class BonusDecorator extends ScoringDecorator {
    public BonusDecorator(ScoringStrategy scoringStrategy) {
        super(scoringStrategy);
    }

    @Override
    public int calculateScore(Submission submission) {
        int score = wrappedStrategy.calculateScore(submission);

        if (submission.getVerdict() == Verdict.ACCEPTED
                && submission.getPreviousFailedAttempts() == 0) {
            score += 50;
            System.out.println("First attempt bonus: +50");
        }

        return score;
    }
}
