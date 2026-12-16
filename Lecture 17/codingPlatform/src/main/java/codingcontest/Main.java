package main.java.codingcontest;

import main.java.codingcontest.contest.Contest;
import main.java.codingcontest.model.*;
import main.java.codingcontest.scoring.*;
import main.java.codingcontest.scoring.decorator.*;
import main.java.codingcontest.filter.ProblemFilter;

import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // 1. Create problems

        Problem twoSum = new Problem(
                "P1", "Two Sum",
                Difficulty.EASY, "Arrays", 100
        );

        Problem longestSubstring = new Problem(
                "P2", "Longest Substring",
                Difficulty.MEDIUM, "Strings", 200
        );

        Problem mergeIntervals = new Problem(
                "P3", "Merge Intervals",
                Difficulty.MEDIUM, "Arrays", 200
        );

        Problem nQueens = new Problem(
                "P4", "N-Queens",
                Difficulty.HARD, "Backtracking", 300
        );

        List<Problem> problems = Arrays.asList(
                twoSum,
                longestSubstring,
                mergeIntervals,
                nQueens
        );


        // 2. Strategy Pattern: Select base scoring algorithm

        ScoringStrategy scoringStrategy =
                new DifficultyScoringStrategy();

        // 3. Decorator Pattern: Add bonus and penalty rules

        scoringStrategy = new BonusDecorator(scoringStrategy);
        scoringStrategy = new PenaltyDecorator(scoringStrategy);


        // 4. Create a coding contest

        Contest contest = new Contest(
                "Weekly Contest 101",
                problems,
                scoringStrategy
        );

        // 5. Register participants
        Participant aditya = new Participant("U1", "Aditya");
        Participant rahul = new Participant("U2", "Rahul");
        Participant priya = new Participant("U3", "Priya");

        contest.registerParticipant(aditya);
        contest.registerParticipant(rahul);
        contest.registerParticipant(priya);

        // 6. Filter problems
        System.out.println("\n===== MEDIUM PROBLEMS =====");

        List<Problem> filteredProblems = ProblemFilter.filter(
                contest.getProblems(),
                Difficulty.MEDIUM,
                null
        );

        for (Problem problem : filteredProblems) {
            System.out.println(problem.getTitle());
        }

        System.out.println("\n===== MEDIUM ARRAY PROBLEMS =====");

        List<Problem> mediumArrayProblems = ProblemFilter.filter(
                contest.getProblems(),
                Difficulty.MEDIUM,
                "Arrays"
        );

        for (Problem problem : mediumArrayProblems) {
            System.out.println(problem.getTitle());
        }

        // 7. Simulate submissions
        // Aditya solves Two Sum on first attempt

        contest.submit("U1", "P1", Verdict.ACCEPTED);


        // Rahul fails twice before solving N-Queens
        contest.submit("U2", "P4", Verdict.WRONG_ANSWER);
        contest.submit("U2", "P4", Verdict.WRONG_ANSWER);
        contest.submit("U2", "P4", Verdict.ACCEPTED);


        // Priya solves Merge Intervals on first attempt
        contest.submit("U3", "P3", Verdict.ACCEPTED);

        // Prevent duplicate scoring
        contest.submit("U1", "P1", Verdict.ACCEPTED);

        // 8. Display leaderboard
        contest.showLeaderboard();
    }
}