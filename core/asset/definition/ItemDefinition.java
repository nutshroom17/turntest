package asset.definition;

import effect.Effect;
import effect.EffectInfo;

public record ItemDefinition(
    String id,
    String name,
    int price,
    int maxStack,
    boolean unique,
    EffectInfo itemEffect

) implements Item {
    
    public ItemDefinition {
        if(id == null || id.equals("") || name == null || name.equals("") || price < 0 || maxStack <= 0) {
            throw new IllegalArgumentException("Invalid item: " + id);
        }
        if(maxStack > 1 && unique) {
            throw new IllegalStateException("Invalid uniquement: " + id);
        }
    }
}