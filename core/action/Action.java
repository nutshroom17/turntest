package action;

import entity.EntityInfo;

@FunctionalInterface
public interface Action {
    ActionEffectInfo execute(EntityInfo actor, EntityInfo target);
    default String getId() {
        return "";
    }
    default String getName() {
        return "";
    }
}