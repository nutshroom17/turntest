package entity;

public enum EntityPreset {
    WITCH("player", 10, 1, 1, 1),
    MONSTER("enemy",5, 0, 1, 0),
    TEST("enemy",0, 0, 1, 0);

    private final String type;
    private final int baseHP;
    private final int baseATK;
    private final int baseSHD;
    private final int baseSpeed;

    EntityPreset(String type, int baseHP, int baseATK, int baseSHD, int baseSpeed) {
        this.type = type;
        this.baseHP = baseHP;
        this.baseATK = baseATK;
        this.baseSHD = baseSHD;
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
    public int getBaseSHD() {
        return baseSHD;
    }
    public int getBaseSpeed() {
        return baseSpeed;
    }
}