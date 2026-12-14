package prototype.deepcopy;

public class Main {
    public static void main(String[] args) {
        demonstrateShallowCopy();
        System.out.println();
        demonstrateDeepCopy();
    }

    private static GameCharacter createWarrior() {
        return new GameCharacter("Warrior", 100, 50, 30, 70,
                new Weapon("Sword", 50));
    }

    private static void demonstrateShallowCopy() {
        System.out.println("--- Shallow copy ---");
        GameCharacter warrior1 = createWarrior();
        GameCharacter warrior2 = warrior1.shallowCopy();

        warrior2.setHealth(60);
        warrior2.getWeapon().setDamage(100);

        printComparison(warrior1, warrior2);
    }

    private static void demonstrateDeepCopy() {
        System.out.println("--- Deep copy ---");
        GameCharacter warrior1 = createWarrior();
        GameCharacter warrior2 = warrior1.copy();

        warrior2.setHealth(60);
        warrior2.getWeapon().setDamage(100);

        printComparison(warrior1, warrior2);
    }

    private static void printComparison(GameCharacter original, GameCharacter copy) {
        System.out.println("Original: " + original);
        System.out.println("Copy:     " + copy);
        System.out.println("Same character object? " + (original == copy));
        System.out.println("Same weapon object?    " + (original.getWeapon() == copy.getWeapon()));
    }
}
