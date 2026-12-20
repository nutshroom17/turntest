package entity;

public enum EntityPreset {
    WITCH("player", 20, 5, 2, 1),
    MONSTER("enemy",15, 5, 1, 0),
    TEST("enemy",0, 5, 1, 0);

    private final String type;
    private final int baseHP;
    private final int baseATK;
    private final int baseDEF;
    private final int baseSpeed;

    EntityPreset(String type, int baseHP, int baseATK, int baseDEF, int baseSpeed) {
        this.type = type;
        this.baseHP = baseHP;
        this.baseATK = baseATK;
        this.baseDEF = baseDEF;
        this.baseSpeed = baseSpeed;
    }
    public String getType() {
        return type;
    }
    public int getBaseHP() {
        return baseHP;
    }
    public int getBaseATK() {
        return baseATK;
    }
    public int getBaseDEF() {
        return baseDEF;
    }
    public int getBaseSpeed() {
        return baseSpeed;
    }
}