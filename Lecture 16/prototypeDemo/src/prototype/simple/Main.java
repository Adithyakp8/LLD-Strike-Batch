package prototype.simple;

public class Main {
    public static void main(String[] args) {
        GameCharacter warrior1 =
                new GameCharacter("Warrior", 100, 50, 30, 70);

        GameCharacter warrior2 = warrior1.copy();

        warrior2.setHealth(60);

        System.out.println("Original: " + warrior1);
        System.out.println("Copy:     " + warrior2);
        System.out.println("Same character object? " + (warrior1 == warrior2));
    }
}
