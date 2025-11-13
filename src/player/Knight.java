package player;

import enemy.Enemy;
import game.AttacksManager;

import java.util.ArrayList;
import java.util.List;

public class Knight extends Player {
    public Knight(String name) {
        super(name);
        attack = 10;
        defense = (int) (attack * 0.5);
        speed = 8;
        this.attackMoves = new ArrayList<>();
        this.attackMoves.addAll(
                List.of(
                        new AttacksManager("Sword Strike", 1.0),
                        new AttacksManager("Shield Bash", 0.5),
                        new AttacksManager("Charging Lunge", 1.75)
                )
        );
    }

    @Override
    public void attack(Enemy enemy) {

    }

    @Override
    public String getClassType() {
        return "";
    }
}
