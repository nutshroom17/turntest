package action;

import entity.EntityInfo;
import entity.EntitySnapshot;

@FunctionalInterface
public interface ActionExecutor {
    ActionEffectInfo execute(EntitySnapshot actor, EntitySnapshot target);
}