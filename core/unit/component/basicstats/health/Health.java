package unit.component.basicstats.health;

import java.util.List;

import unit.UnitComponent;
import unit.UnitContext;
import unit.UnitPreset;

public class Health implements UnitComponent {
    private int MaxHP;
    private int HP;

    public Health(UnitPreset preset) {
        this.MaxHP = preset.getBaseHP();
        this.HP = preset.getBaseHP();
    }

    @Override
    public int priority() {
        return 100;
    }

    @Override
    public List<? extends UnitContext> onTurnStart(){
        return List.of();
    };
    @Override
    public List<? extends UnitContext> onTurnEnd(){
        return List.of();
    };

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