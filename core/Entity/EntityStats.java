package entity;

public class EntityStats {
    private final int MaxHP;
    private int HP;
    private int ATK;
    private int DEF;
    private int speed;
    private boolean isActive;

    public EntityStats(EntityPreset preset) {
        MaxHP = preset.getBaseHP();
        this.HP = preset.getBaseHP();
        this.ATK = preset.getBaseATK();
        this.DEF = preset.getBaseDEF();
        this.speed = preset.getBaseSpeed();
        this.isActive = true;
    }

    public void takeDamage(int damage) {
        HP = Math.max(HP - damage, 0);
    }
    public void heal(int healing) {
        HP = Math.min(HP + healing, MaxHP);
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