package asset.inventory;

import effect.EffectInfo;

public interface InventoryEntry {
    String getId();
    String getName();
    int getQuantity();
    EffectInfo getEffect();
}