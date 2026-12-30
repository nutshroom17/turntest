package unit;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import effect.EffectType;
import entity.data.EntityPreset;
import entity.sofia.BonusStats;

import unit.UnitInfo.*;

public class UnitStats {

    private final int MaxSHD = 99;
    private UnitPreset preset;
    private int MaxHP;
    private int HP;
    private int ATK;
    private int SHD;
    private int initialSHD;
    private int drawable;

    public UnitStats(UnitPreset preset) {
        this.preset = preset;
        this.MaxHP = preset.getBaseHP();
        this.HP = preset.getBaseHP();
        this.ATK = preset.getBaseATK();
        this.SHD = preset.getBaseSHD();
        this.initialSHD = 0;
        this.drawable = 3;
    }

    public UnitContext apply(EffectType type, int amount) {
        return switch (type) {
            case DAMAGE -> takeDamage(amount);
            case HEALING -> heal(amount);
            case GAIN_SHD -> gainShield(amount);
        };
    }

    public void adaptBonus(BonusStats bonusStats){
        // 半永久属性
        MaxHP = Math.max(preset.getBaseHP() + bonusStats.bonusHP(), 1);
        ATK = preset.getBaseATK() + bonusStats.bonusATK();
        initialSHD = bonusStats.bonusSHD();

        // 临时属性
        if(HP > MaxHP) {
            HP = MaxHP;
        }
        if(SHD > MaxSHD) {
            SHD = MaxSHD;
        }
    }

    public void recover() {
        HP = MaxHP;
        resetShield();
    }

    protected void resetShield() {
        SHD = Math.min(
            preset.getBaseSHD() + initialSHD,
            MaxSHD
        );
    }
    
    private List<StatRequest> clearSHD(int shieldDamage) {
        List<StatRequest> requests = new ArrayList<>();
        int calculatedShieldDamage = Math.max(shieldDamage, 0);
        int actualDamage = Math.min(calculatedShieldDamage, this.SHD);
        this.SHD -= actualDamage;
        requests.add(new StatRequest(StatOperationType.ABSORB_DAMAGE, actualDamage));

        return List.copyOf(requests);
    }

    private UnitContext takeDamage(int damage) {
        List<StatRequest> requests = new ArrayList<>();
        int calculatedDamage = Math.max(damage, 0);
        int shieldDamage = 0;
        if(this.SHD > 0 && calculatedDamage > 0) {
            List<StatRequest> removedSHD = clearSHD(calculatedDamage);
            shieldDamage = removedSHD.get(0).amount();
            calculatedDamage -= shieldDamage;
        }
        requests.add(new StatRequest(StatOperationType.ABSORB_DAMAGE, shieldDamage));
        int actualDamage = Math.min(calculatedDamage, HP);
        this.HP -= actualDamage;
        requests.add(new StatRequest(StatOperationType.DAMAGE, actualDamage));
        return new UnitContext(
            EffectType.DAMAGE,
            List.copyOf(requests)
        );
    }

    private UnitContext heal(int healing) {
        List<StatRequest> requests = new ArrayList<>();
        int calculatedHealing = Math.max(healing, 0);
        int actualHealing = Math.min(calculatedHealing, MaxHP - HP);
        this.HP += actualHealing;
        requests.add(new StatRequest(StatOperationType.HEAL, actualHealing));
        return new UnitContext(
            EffectType.HEALING,
            List.copyOf(requests)
        );
    }

    private UnitContext gainShield(int healing) {
        List<StatRequest> requests = new ArrayList<>();
        int calculatedShieldUp = Math.max(healing, 0);
        int actualShieldUp = Math.min(calculatedShieldUp, MaxSHD - this.SHD);
        this.SHD += actualShieldUp;
        requests.add(new StatRequest(StatOperationType.GAIN_SHD, actualShieldUp));
        return new UnitContext(
            EffectType.GAIN_SHD,
            List.copyOf(requests)
        );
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

    public void setDrawable(int drawable) {
        this.drawable = drawable;
    }
    public int getDrawable() {
        return drawable;
    }

    public StatsSnapshot takeSnapshot() {
        return new StatsSnapshot(
            HP,
            ATK,
            SHD,
            MaxHP
        );
    }

}