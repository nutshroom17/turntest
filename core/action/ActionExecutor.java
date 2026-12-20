package action;

import entity.EntityInfo;

@FunctionalInterface
public interface ActionExecutor {
    ActionEffectInfo execute(EntityInfo actor, EntityInfo target);
}