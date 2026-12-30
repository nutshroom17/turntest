package unit.component;

import unit.UnitComponent;
import unit.UnitPreset;

public class HealthComponent implements UnitComponent {
    private int MaxHP;
    private int HP;

    public HealthComponent(UnitPreset preset) {
        this.MaxHP = preset.getBaseHP();
        this.HP = preset.getBaseHP();
    }

    @Override
    public void onBattleStart(){};
    @Override
    public void onTurnStart(){};
    @Override
    public void onTurnEnd(){};
    @Override
    public void onBattleEnd(){};

    public int heal(int healing) {

        int calculated = Math.max(healing, 0);

        int actual = Math.min(calculated, MaxHP - HP);

        HP += actual;
        
        return actual;
    }

    public int lose(int damage) {

        int calculated = Math.max(damage, 0);

        int actual = Math.min(calculated, HP);

        HP -= actual;
        
        return actual;
    }

    public int HP() {
        return HP;
    }

    public int MaxHP() {
        return MaxHP;
    }
}