package entity.data;

public enum EntityPreset {
    WITCH("player", 10, 0, 1, 3, ""),
    MONSTER("enemy",5, 0, 0, 1,""),
    ALIEN("enemy",8, 1, 2, 1,"It seems like not T**opi."),
    DEMON_KING("enemy",15, 3, 5, 0,"Your Daddy right here is The Demon King!"),
    TEST("enemy",0, 0, 1, 0,"");

    private final String type;
    private final int baseHP;
    private final int baseATK;
    private final int baseSHD;
    private final int baseSTA;
    private final String spawn;

    EntityPreset(String type, int baseHP, int baseATK, int baseSHD, int baseSTA, String spawn) {
        this.type = type;
        this.baseHP = baseHP;
        this.baseATK = baseATK;
        this.baseSHD = baseSHD;
        this.baseSTA = baseSTA;
        this.spawn = spawn;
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
    public int getBaseSTA() {
        return baseSTA;
    }
    public String getSpawn() {
        return spawn;
    }
}