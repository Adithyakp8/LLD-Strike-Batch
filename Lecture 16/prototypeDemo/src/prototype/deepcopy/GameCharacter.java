package prototype.deepcopy;

import java.util.Objects;
import prototype.Prototype;

public class GameCharacter implements Prototype<GameCharacter> {
    private String type;
    private int health;
    private int attackPower;
    private int speed;
    private int defence;
    private Weapon weapon;

    public GameCharacter(String type, int health, int attackPower,
                         int speed, int defence, Weapon weapon) {
        this.type = type;
        this.health = health;
        this.attackPower = attackPower;
        this.speed = speed;
        this.defence = defence;
        this.weapon = Objects.requireNonNull(weapon, "weapon");
    }

    private GameCharacter(GameCharacter original) {
        this.type = original.type;
        this.health = original.health;
        this.attackPower = original.attackPower;
        this.speed = original.speed;
        this.defence = original.defence;

        // Deep copy: create a separate mutable Weapon object.
        this.weapon = original.weapon.copy();
    }

    @Override
    public GameCharacter copy() {
        return new GameCharacter(this);
    }

    // For demonstration: the new character shares the original weapon.
    public GameCharacter shallowCopy() {
        return new GameCharacter(type, health, attackPower, speed, defence, weapon);
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public Weapon getWeapon() {
        return weapon;
    }

    @Override
    public String toString() {
        return "GameCharacter{type='" + type + "', health=" + health
                + ", attackPower=" + attackPower + ", speed=" + speed
                + ", defence=" + defence + ", weapon=" + weapon + "}";
    }
}
