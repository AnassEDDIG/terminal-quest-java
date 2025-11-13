package enemy;

import player.Player;

public class Goblin extends Enemy {

    public Goblin() {
        type = "GOBLIN";
        attack = 5;
        health = 100;
        defense = 3;
        speed = 5;
        mana = 45;
        goldReward = 50;
        ExpReward = 100;
    }

    @Override
    void attack(Player player) {
        player.takeDamage(attack);
    }

}
