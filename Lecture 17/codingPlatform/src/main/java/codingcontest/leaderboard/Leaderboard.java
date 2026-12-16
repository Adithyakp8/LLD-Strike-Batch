package main.java.codingcontest.leaderboard;

import main.java.codingcontest.model.Participant;

import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.Map;

public class Leaderboard {
    public static void display(
            Collection<Participant> participants,
            Map<String, Integer> scores) {

        List<Participant> rankedParticipants = participants.stream()
                .sorted(Comparator.comparingInt(
                        (Participant p) -> scores.getOrDefault(p.getId(), 0)
                ).reversed())
                .collect(Collectors.toList());

        System.out.println("\n===== LEADERBOARD =====");

        int rank = 0;
        int position = 0;
        int previousScore = -1;

        for (Participant participant : rankedParticipants) {
            position++;
            int score = scores.getOrDefault(participant.getId(), 0);

            if (score != previousScore) {
                rank = position;
            }

            System.out.println(rank + ". " + participant.getName()
                    + " - " + score + " points");
            previousScore = score;
        }
    }
}
