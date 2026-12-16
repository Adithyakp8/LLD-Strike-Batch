package main.java.codingcontest.model;

public class Problem {
    private final String id;
    private final String title;
    private final Difficulty difficulty;
    private final String category;
    private final int points;

    public Problem(String id, String title, Difficulty difficulty,
                   String category, int points) {
        this.id = id;
        this.title = title;
        this.difficulty = difficulty;
        this.category = category;
        this.points = points;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public String getCategory() {
        return category;
    }

    public int getPoints() {
        return points;
    }
}
