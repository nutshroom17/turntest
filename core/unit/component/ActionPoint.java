
package unit.component;

import unit.UnitPreset;

import unit.UnitInfo.*;

public class ActionPoint {
    private int MaxAP;
    private int AP;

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