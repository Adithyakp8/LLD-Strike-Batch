package prototype.deepcopy;

import prototype.Prototype;

public class Weapon implements Prototype<Weapon> {
    private String name;
    private int damage;

    public Weapon(String name, int damage) {
        this.name = name;
        this.damage = damage;
    }

    private Weapon(Weapon original) {
        this.name = original.name;
        this.damage = original.damage;
    }

    @Override
    public Weapon copy() {
        return new Weapon(this);
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public int getDamage() {
        return damage;
    }

    @Override
    public String toString() {
        return "Weapon{name='" + name + "', damage=" + damage + "}";
    }
}
