// Practice 1. Write the class by the task sheet, then run Arena.java.

public class Mob {

    // TODO 1: fields name, hp, power
    public String name;
    public int hp;
    public int power;

    // TODO 2: true if hp is more than 0
    public boolean isAlive() {
        return hp > 0;
    }

    // TODO 3: hp goes down by amount, but never below 0
    public void takeDamage(int amount) {
        hp = hp - amount;
        if (hp < 0) {
            hp = 0;
        }
    }

    // TODO 4: if this mob is alive, the target takes damage equal to this mob's power
    public void attack(Mob target) {
        if (isAlive()) {
            target.takeDamage(power);
        }
    }

    // TODO 5: text like "Zombie (hp 12)"
    public String info() {
        return name + " (hp " + hp + ")";
    }

    // BONUS: hp goes up by amount, but never above 20
    public void heal(int amount) {
        hp = hp + amount;
        if (hp > 20) {
            hp = 20;
        }
    }
}