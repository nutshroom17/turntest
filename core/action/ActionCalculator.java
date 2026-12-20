package action;

import entity.EntitySnapshot;

@FunctionalInterface
public interface ActionCalculator {
    int calculate(EntitySnapshot actor, EntitySnapshot recipient);
}