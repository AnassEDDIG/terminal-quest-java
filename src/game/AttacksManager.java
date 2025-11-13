package game;

public class AttacksManager {
    String attackName;
    double multiplier;

    public AttacksManager(String attackName, double multiplier) {
        this.attackName = attackName;
        this.multiplier = multiplier;
    }

    @Override
    public String toString() {
        return attackName + " (x" + multiplier + " Attack)";
    }

}
