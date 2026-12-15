package Entity;

public class Entitiestats {
    private int HP;
    private int ATK;
    private int DEF;
    private int speed;
    private boolean isActive;
    private boolean isDead;

    public Entitiestats(EntityPreset preset) {
        this.HP = preset.getBaseHP();
        this.ATK = preset.getBaseATK();
        this.DEF = preset.getBaseDEF();
        this.speed = preset.getBaseSpeed();
        this.isActive = true;
        this.isDead = false;
    }

    public int getHP() {
        return HP;
    }

    public void setHP(int HP) {
        this.HP = HP;
    }

    public int getATK() {
        return ATK;
    }

    public void setATK(int ATK) {
        this.ATK = ATK;
    }

    public int getDEF() {
        return DEF;
    }

    public void setDEF(int DEF) {
        this.DEF = DEF;
    }

    public int getSpeed() {
        return this.speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }
    public boolean isDead() {
        return isDead;
    }
    public void setDead(boolean isDead) {
        this.isDead = isDead;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean isActive) {
        this.isActive = isActive;
    }
}