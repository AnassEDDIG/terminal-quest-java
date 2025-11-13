package player;

import enemy.Enemy;
import game.AttacksManager;
import utility.Box;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public abstract class Player {
    protected String name;
    protected int attack;
    protected int defense;
    protected int speed;
    protected int maxHealth;
    protected int maxMana;
    protected int health = 100;
    protected int mana = 100;
    protected int level = 1;
    protected int gold = 0;
    protected ArrayList<AttacksManager> attackMoves;

    public Player(String name) {
        this.name = name;
    }

    public abstract void attack(Enemy enemy);

    public abstract String getClassType();

    // Shared methods
    public void defend() {

    }

    public void takeDamage(int damage) {
    }


    public void gainXP(int amount) {
    }

    public void levelUp() {
    }

    public boolean isAlive() {
        return health > 0;
    }

    public void displayStats() {
        var statsData = Map.of(
                "LVL", level,
                "HP", health,
                "ATK", attack,
                "DEF", defense,
                "MANA", mana,
                "SPEED", speed,
                "GOLD", gold
        );

        HashMap<String, Integer> stats = new HashMap<>(statsData);
        Box.boxen("Your Stats", stats);
    }

    public void restoreHealth(int amount) {
    }

    public void restoreMana(int amount) {
    }
}