package enemy;

import player.Player;
import utility.Box;

import java.util.HashMap;

public abstract class Enemy {

    protected String type;
    protected int attack;
    protected int defense;
    protected int speed;
    protected int health;
    protected int mana;
    protected int goldReward;
    protected int ExpReward;
    
    abstract void attack(Player player);

    public void takeDamage(int damage) {
        health -= damage;
    }

    public boolean isAlive() {
        return health > 0;
    }

    public void displayStats() {
        HashMap<String, Integer> stats = new HashMap<>();
        stats.put("HP", health);
        Box.boxen("Your Stats", stats);
    }

}
