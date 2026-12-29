package entity.sofia;

import entity.data.EntityPreset;
import entity.data.EntityStats;

public class SofiaStats extends EntityStats {
    private int MaxSTA;
    private int STA;
    public SofiaStats(EntityPreset preset) {
        super(preset);
        this.MaxSTA = preset.getBaseSTA();
        this.STA = preset.getBaseSTA();
    }

    public boolean costSTA(int cost) {
        if(cost < 0) {
            throw new IllegalArgumentException("Invalid cost.");
        }
        if(cost > STA) return false;
        STA -= cost;
        return true;
    }

    public int getSTA() {
        return STA;
    }
    
    @Override
    public void recover() {
        super.recover();
        recoverSTA();
    }

    public void recoverSTA() {
        this.STA = MaxSTA;
    }
}