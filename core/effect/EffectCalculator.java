package effect;

import entity.data.EntitySnapshot;

@FunctionalInterface
public interface EffectCalculator {
    int calculate(EntitySnapshot actor, EntitySnapshot recipient);
}