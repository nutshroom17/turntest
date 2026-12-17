package combat;

import entity.EntityInfo;

@FunctionalInterface
public interface EntityAction {
    EffectInfo execute(EntityInfo actor, EntityInfo target);
}