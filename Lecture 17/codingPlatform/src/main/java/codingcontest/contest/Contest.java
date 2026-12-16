package main.java.codingcontest.contest;

import main.java.codingcontest.model.*;
import main.java.codingcontest.scoring.ScoringStrategy;
import main.java.codingcontest.leaderboard.Leaderboard;

import java.util.*;

public class Contest {

    private final String name;
    private final ScoringStrategy scoringStrategy;

    private final Map<String, Problem> problems = new LinkedHashMap<>();
    private final Map<String, Participant> participants = new LinkedHashMap<>();
    private final Map<String, Integer> scores = new HashMap<>();
    private final List<Submission> submissions = new ArrayList<>();

    private final Map<AttemptKey, Integer> failedAttempts = new HashMap<>();
    private final Set<AttemptKey> solvedProblems = new HashSet<>();


    private static class AttemptKey {

        private final String participantId;
        private final String problemId;

        public AttemptKey(String participantId, String problemId) {
            this.participantId = participantId;
            this.problemId = problemId;
        }

        @Override
        public boolean equals(Object obj) {

            if (this == obj) return true;
            if (!(obj instanceof AttemptKey)) return false;

            AttemptKey other = (AttemptKey) obj;

            return Objects.equals(participantId, other.participantId)
                    && Objects.equals(problemId, other.problemId);
        }

        @Override
        public int hashCode() {
            return Objects.hash(participantId, problemId);
        }
    }


    public Contest(String name, List<Problem> problems,
                   ScoringStrategy scoringStrategy) {

        this.name = name;
        this.scoringStrategy = Objects.requireNonNull(scoringStrategy);

        for (Problem problem : problems) {
            addProblem(problem);
        }

        System.out.println("Contest created: " + name);
    }


    // Prototype Pattern
    public Contest copy(String newName) {

        return new Contest(
                newName,
                new ArrayList<>(this.problems.values()),
                this.scoringStrategy
        );
    }


    public void addProblem(Problem problem) {

        if (problems.putIfAbsent(problem.getId(), problem) != null) {
            throw new IllegalArgumentException("Duplicate problem ID");
        }
    }


    public void registerParticipant(Participant participant) {

        if (participants.containsKey(participant.getId())) {
            return;
        }

        participants.put(participant.getId(), participant);
        scores.put(participant.getId(), 0);

        System.out.println(
                participant.getName() + " registered in " + name
        );
    }


    public void submit(String participantId,
                       String problemId,
                       Verdict verdict) {

        Participant participant = participants.get(participantId);
        Problem problem = problems.get(problemId);

        if (participant == null || problem == null || verdict == null) {

            System.out.println("Invalid participant, problem or verdict");
            return;
        }

        AttemptKey key = new AttemptKey(participantId, problemId);

        // Prevent earning points for the same problem twice
        if (solvedProblems.contains(key)) {

            System.out.println("Problem already solved!");
            return;
        }

        int previousFailures = failedAttempts.getOrDefault(key, 0);

        Submission submission = new Submission(
                participant,
                problem,
                verdict,
                previousFailures
        );

        submissions.add(submission);

        System.out.println(
                "\n" + participant.getName() + " submitted "
                        + problem.getTitle() + ": " + verdict
        );

        if (verdict == Verdict.WRONG_ANSWER) {

            failedAttempts.merge(key, 1, Integer::sum);

            System.out.println("Points earned: 0");
            return;
        }

        int score = Math.max(
                0,
                scoringStrategy.calculateScore(submission)
        );

        scores.merge(participantId, score, Integer::sum);

        solvedProblems.add(key);

        System.out.println("Points earned: " + score);
    }


    public List<Problem> getProblems() {

        return Collections.unmodifiableList(
                new ArrayList<>(problems.values())
        );
    }


    public void showLeaderboard() {

        System.out.println("\nContest: " + name);

        Leaderboard.display(participants.values(), scores);
    }
}