package entity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import equipment.Equipment.*;

public class EntityStats {
    private final int MaxSHD = 99;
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

    public Map<String, Integer> removeSHD(int shieldDamage) {
        Map<String, Integer> shieldDamages = new HashMap<>();
        int calculatedSheildDamage = Math.max(shieldDamage, 0);
        int actualDamage = Math.min(calculatedSheildDamage, this.SHD);
        this.SHD -= actualDamage;
        shieldDamages.put("SHD_DMG", actualDamage);
        return Map.copyOf(shieldDamages);
    }

    public Map<String, Integer> takeDamage(int damage) {
        Map<String, Integer> damages = new HashMap<>();
        int calculatedDamage = Math.max(damage, 0);
        int shieldDamage = 0;
        if(this.SHD > 0 && calculatedDamage > 0) {
            Map<String, Integer> removedSHD = removeSHD(calculatedDamage);
            shieldDamage = removedSHD.get("SHD_DMG");
            calculatedDamage -= shieldDamage;
        }
        damages.put("SHD_DMG", shieldDamage);
        int actualDamage = Math.min(calculatedDamage, HP);
        this.HP -= actualDamage;
        damages.put("HP_DMG", actualDamage);
        return Map.copyOf(damages);
    }

    public Map<String, Integer> heal(int healing, int enhancedHP) {
        Map<String, Integer> healings = new HashMap<>();
        int calculatedHealing = Math.max(healing, 0);
        int actualHealing = Math.min(calculatedHealing, enhancedHP - HP);
        this.HP += actualHealing;
        healings.put("HEAL", actualHealing);
        return Map.copyOf(healings);
    }

    public Map<String, Integer> shieldUp(int healing) {
        Map<String, Integer> shields = new HashMap<>();
        int calculatedShieldUp = Math.max(healing, 0);
        int actualShieldUp = Math.min(calculatedShieldUp, MaxSHD - this.SHD);
        this.SHD += actualShieldUp;
        shields.put("SHD_UP", actualShieldUp);
        return Map.copyOf(shields);
    }

    // HP修正
    public void adaptHP(int currentMaxHP) {
        if(this.HP > currentMaxHP) {
            HP = currentMaxHP;
        }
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
    public int getMaxHP() {
        return MaxHP;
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