package entity.sofia;

public record BonusStats(
    int bonusHP,
    int bonusATK,
    int bonusSHD
) {
    public static final BonusStats EMPTY = new BonusStats(0, 0, 0);
    public BonusStats {
        if (bonusSHD < 0) throw new IllegalArgumentException("Invalid equipment stats");
    }
}