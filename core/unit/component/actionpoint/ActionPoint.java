
package unit.component.actionpoint;

import unit.UnitPreset;

import java.util.List;

import unit.UnitComponent;
import unit.UnitContext;
import unit.UnitInfo.*;

public class ActionPoint implements UnitComponent {
    private int MaxAP;
    private int AP;

    public ActionPoint(UnitPreset preset) {
        this.MaxAP = preset.getBaseAP();
    }

    @Override
    public int priority() {
        return 300;
    }

    @Override
    public List<? extends UnitContext> onBattleStart(){
        int before = AP;
        recover();
        return List.of(new APContext(before, AP));
    };
    @Override
    public List<? extends UnitContext> onTurnStart(){
        int before = AP;
        recover();
        return List.of(new APContext(before, AP));
    };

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