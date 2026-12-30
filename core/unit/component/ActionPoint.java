
package unit.component;

import unit.UnitPreset;
import unit.UnitComponent;
import unit.UnitInfo.*;

public class ActionPoint implements UnitComponent {
    private int MaxAP;
    private int AP;

    @Override
    public void onBattleStart(){};
    @Override
    public void onTurnStart(){
        recover();
    };
    @Override
    public void onTurnEnd(){};
    @Override
    public void onBattleEnd(){};

    public ActionPoint(UnitPreset preset) {
        this.MaxAP = preset.getBaseAP();
        this.AP = preset.getBaseAP();
    }

    public void recover() {
        this.AP = this.MaxAP;
    }

    public boolean cost(int amount) {
        if(amount < 0) {
            throw new IllegalArgumentException("Invalid AP cost.");
        }
        if(amount > AP) return false;
        AP -= amount;
        return true;
    }

    public int getAP() {
        return AP;
    }

    public int getMaxAP() {
        return MaxAP;
    }

    public APSnapshot takeSnapshot() {
        return new APSnapshot(AP, MaxAP);
    }
}