package action;

import java.util.Objects;

import entity.EntityInfo;
import entity.EntitySnapshot;

public record Action(
    String id,
    String name,
    ActionExecutor executor
) {
    // 构造器隐式拥有与组件相同的参数
    public Action {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Invalid id");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Invalid name");
        }
        //如果传入的对象为null，抛出空指针异常，否则原样返回
        Objects.requireNonNull(executor);
    }

    // 委托executor
    public ActionEffectInfo execute(EntitySnapshot actor, EntitySnapshot target) {
        return executor.execute(actor, target);
    }
}