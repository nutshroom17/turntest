package entity;

import combat.ActionResult;

public interface Action {
    // 接口自动public static final化
    Action ATTACK = new Attack();
    public ActionResult excute(Entity actor, Entity target);
}