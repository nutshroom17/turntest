package action;

import entity.data.EntitySnapshot;

@FunctionalInterface
public interface ActionCalculator {
    int calculate(EntitySnapshot actor, EntitySnapshot recipient);
}