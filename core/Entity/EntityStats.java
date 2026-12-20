package entity;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EntityStats {
    private final int MaxHP;
    private int HP;
    private int ATK;
    private int SHD;
    private int speed;

    public EntityStats(EntityPreset preset) {
        MaxHP = preset.getBaseHP();
        this.HP = preset.getBaseHP();
        this.ATK = preset.getBaseATK();
        this.SHD = preset.getBaseSHD();
        this.speed = preset.getBaseSpeed();
    }

    public Map<String, Integer> takeDamage(int damage) {
        Map<String, Integer> damages = new HashMap<>();
        int calculatedDamage = Math.max(damage, 0);
        if(this.SHD > 0) {
            int sheildDamage = Math.min(calculatedDamage, this.SHD);
            this.SHD -= sheildDamage;
            calculatedDamage -= sheildDamage;
            damages.put("DMG_SHD", sheildDamage);
        }
        int actualDamage = Math.min(calculatedDamage, HP);
        this.HP -= actualDamage;
        damages.put("DMG_HP", actualDamage);
        return damages;
    }

    public Map<String, Integer> heal(int healing) {
        Map<String, Integer> healings = new HashMap<>();
        int calculatedHealing = Math.max(healing, 0);
        int actualHealing = Math.min(calculatedHealing, MaxHP - HP);
        this.HP += actualHealing;
        healings.put("HEAL", actualHealing);
        return healings;
    }

    public Map<String, Integer> shieldUp(int healing) {
        Map<String, Integer> shields = new HashMap<>();
        int calculatedShieldUp = Math.max(healing, 0);
        int actualShieldUp = Math.min(calculatedShieldUp, 999);
        this.SHD += actualShieldUp;
        shields.put("SHD_UP", actualShieldUp);
        return shields;
    }
    public int getHP() {
        return HP;
    }

    public int getATK() {
        return ATK;
    }

    public int getSHD() {
        return SHD;
    }

    // public void setSHD(int SHD) {
    //     this.SHD = SHD;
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