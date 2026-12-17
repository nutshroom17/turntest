package entity;

@FunctionalInterface
public interface EntityAction {
    EffectInfo execute(EntityInfo actor, EntityInfo target);
}