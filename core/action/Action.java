package action;

import entity.EntityInfo;

public record Action(
    String id,
    String name,
    ActionExecutor executor
) {
    // 委托executor
    public ActionEffectInfo execute(EntityInfo actor, EntityInfo target) {
        return executor.execute(actor, target);
    }
}