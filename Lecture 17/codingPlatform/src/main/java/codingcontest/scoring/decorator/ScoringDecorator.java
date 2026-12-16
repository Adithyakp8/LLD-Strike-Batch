package main.java.codingcontest.scoring.decorator;

import main.java.codingcontest.scoring.ScoringStrategy;

public abstract class ScoringDecorator implements ScoringStrategy {
    protected final ScoringStrategy wrappedStrategy;

    public ScoringDecorator(ScoringStrategy wrappedStrategy) {
        this.wrappedStrategy = wrappedStrategy;
    }
}
