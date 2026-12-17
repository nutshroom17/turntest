package action;

import entity.EntityInfo;

@FunctionalInterface
public interface Action {
    ActionEffectInfo execute(EntityInfo actor, EntityInfo target);
}