package player;

import enemy.Enemy;

public class Knight extends Player{
    public Knight(String name) {
        super(name);
        attack = 10;
        defense = (int) (attack  * 0.5);
        speed = 8;
    }

    @Override
    public void attack(Enemy enemy) {

    }

    @Override
    public String getClassType() {
        return "";
    }
}
