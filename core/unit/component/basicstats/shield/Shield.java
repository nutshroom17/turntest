package unit.component.basicstats.shield;

import java.util.List;

import unit.UnitComponent;
import unit.UnitContext;
import unit.UnitPreset;

public class Shield implements UnitComponent {
    private int MaxSHD = 99;
    private int SHD;

    public Shield(UnitPreset preset) {
        this.SHD = preset.getBaseSHD();
    }

    @Override
    public int priority() {
        return 200;
    }

    @Override
    public List<? extends UnitContext> onTurnStart(){
        return List.of();
    };
    @Override
    public List<? extends UnitContext> onTurnEnd(){
        return List.of();
    };

    public int gain(int gaining) {

        int calculated = Math.max(gaining, 0);

        int actual = Math.min(calculated, MaxSHD - SHD);

        SHD += actual;
        
        return actual;
    }

    public int absorb(int damage) {

        int calculated = Math.max(damage, 0);

        int actual = Math.min(calculated, SHD);

        SHD -= actual;
        
        return actual;
    }
}