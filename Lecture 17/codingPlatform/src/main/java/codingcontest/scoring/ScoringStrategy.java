package main.java.codingcontest.scoring;

import main.java.codingcontest.model.Submission;

public interface ScoringStrategy {
    int calculateScore(Submission submission);
}
