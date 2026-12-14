// Practice 1. Ready file: run it after every TODO in Mob.java.

public class Arena {

    public static void main(String[] args) {
        Mob zombie = new Mob();
        zombie.name = "Zombie";
        zombie.hp = 20;
        zombie.power = 3;

        Mob knight = new Mob();
        knight.name = "Knight";
        knight.hp = 15;
        knight.power = 4;

        System.out.println("Fight: " + zombie.info() + " vs " + knight.info());

        int round = 1;
        while (zombie.isAlive() && knight.isAlive() && round <= 20) {
            knight.attack(zombie);
            zombie.attack(knight);
            System.out.println("Round " + round + ": " + bar(zombie) + "   " + bar(knight));
            round++;
        }

        if (knight.isAlive() && !zombie.isAlive()) {
            System.out.println("Winner: " + knight.name);
        } else if (zombie.isAlive() && !knight.isAlive()) {
            System.out.println("Winner: " + zombie.name);
        } else {
            System.out.println("No winner yet: finish the TODOs in Mob.java");
        }

        // BONUS: the winner heals and fights a third mob
        Mob winner = knight.isAlive() ? knight : zombie;
        winner.heal(10);

        Mob spider = new Mob();
        spider.name = "Spider";
        spider.hp = 10;
        spider.power = 2;

        System.out.println();
        System.out.println("Bonus fight: " + winner.info() + " vs " + spider.info());

        round = 1;
        while (winner.isAlive() && spider.isAlive() && round <= 20) {
            winner.attack(spider);
            spider.attack(winner);
            System.out.println("Round " + round + ": " + bar(winner) + "   " + bar(spider));
            round++;
        }

        if (winner.isAlive()) {
            System.out.println("Winner: " + winner.name);
        } else {
            System.out.println("Winner: " + spider.name);
        }

        Checks.run();
    }

    static String bar(Mob m) {
        String s = m.name + " ";
        for (int i = 0; i < 20; i++) {
            s = s + (i < m.hp ? "#" : ".");
        }
        return s + " " + m.hp;
    }

    class Checks {

        static int passed = 0;
        static int failed = 0;

        static void check(String name, boolean ok, String hint) {
            if (ok) {
                passed++;
                System.out.println("  [OK]   " + name);
            } else {
                failed++;
                System.out.println("  [FAIL] " + name + "  ->  " + hint);
            }
        }

        static Mob mob(String name, int hp, int power) {
            Mob m = new Mob();
            m.name = name;
            m.hp = hp;
            m.power = power;
            return m;
        }

        static void run() {
            System.out.println();
            System.out.println("Checks");
            try {
                Mob a = mob("A", 5, 1);
                Mob dead = mob("B", 0, 1);
                check("isAlive", a.isAlive() && !dead.isAlive(), "return hp > 0;");

                Mob t = mob("T", 10, 1);
                t.takeDamage(4);
                check("takeDamage lowers hp", t.hp == 6, "hp = hp - amount;");

                t.takeDamage(50);
                check("hp never goes below 0", t.hp == 0, "if (hp < 0) hp = 0;");

                Mob hitter = mob("H", 10, 3);
                Mob target = mob("T", 10, 1);
                hitter.attack(target);
                check("attack: the target loses the attacker's power", target.hp == 7 && hitter.hp == 10,
                        "target.takeDamage(power);");

                Mob ghost = mob("G", 0, 5);
                Mob victim = mob("V", 10, 1);
                ghost.attack(victim);
                Mob alive = mob("L", 3, 2);
                Mob other = mob("O", 10, 1);
                alive.attack(other);
                check("a dead mob cannot attack, a living one can", victim.hp == 10 && other.hp == 8,
                        "if (isAlive()) { target.takeDamage(power); }");

                check("info", "Zombie (hp 12)".equals(mob("Zombie", 12, 1).info()),
                        "return name + \" (hp \" + hp + \")\";");
            } catch (Exception e) {
                failed++;
                System.out.println("  [FAIL] Mob.java crashed: " + e);
            }
            System.out.println(passed + " passed, " + failed + " failed");
        }
    }
}
