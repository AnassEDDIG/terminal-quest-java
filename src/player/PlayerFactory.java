package player;

public class PlayerFactory {
    public static Player create(int type, String name) {
        return switch (type) {
            case 1 -> new Knight(name);
            default -> throw new IllegalArgumentException("Invalid type");
        };
    }
}
