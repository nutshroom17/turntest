package unit.component;

import unit.UnitComponent;
import unit.UnitPreset;

public class ShieldComponent implements UnitComponent {
    private int MaxSHD;
    private int SHD;

    public ShieldComponent(UnitPreset preset) {
        this.MaxSHD = preset.getBaseSHD();
        this.SHD = preset.getBaseSHD();
    }

    @Override
    public void onBattleStart(){};
    @Override
    public void onTurnStart(){};
    @Override
    public void onTurnEnd(){};
    @Override
    public void onBattleEnd(){};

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