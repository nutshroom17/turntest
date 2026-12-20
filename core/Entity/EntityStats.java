package entity;

public class EntityStats {
    private final int MaxHP;
    private int HP;
    private int ATK;
    private int DEF;
    private int speed;

    public EntityStats(EntityPreset preset) {
        MaxHP = preset.getBaseHP();
        this.HP = preset.getBaseHP();
        this.ATK = preset.getBaseATK();
        this.DEF = preset.getBaseDEF();
        this.speed = preset.getBaseSpeed();
    }

    public int takeDamage(int damage) {
        // 暂时允许返回溢出伤害
        int calculatedDamage = Math.max(damage, 0);
        int actualDamage = Math.min(calculatedDamage, HP);
        HP -= actualDamage;
        return calculatedDamage;
    }

    public int heal(int healing) {
        // 暂时允许返回溢出治疗
        int calculatedHealing = Math.max(healing, 0);
        int actualHealing = Math.min(calculatedHealing, MaxHP - HP);
        HP += actualHealing;
        return calculatedHealing;
    }

    public int getHP() {
        return HP;
    }

    public int getATK() {
        return ATK;
    }

    public int getDEF() {
        return DEF;
    }

    // public void setDEF(int DEF) {
    //     this.DEF = DEF;
    // }

    // public int getSpeed() {
    //     return this.speed;
    // }

    // public void setSpeed(int speed) {
    //     this.speed = speed;
    // }
    // public boolean isDead() {
    //     return HP == 0;
    // }

    // public boolean isActive() {
    //     return isActive;
    // }

    // public void setActive(boolean isActive) {
    //     this.isActive = isActive;
    // }
}