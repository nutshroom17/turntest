package action;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import entity.EntityInfo;
import entity.EntitySnapshot;

public record Action(
    String id,
    String name,
    ActionEffectInfo actionEffect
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
        Objects.requireNonNull(actionEffect);
    }
    private List<Effect> getEffects() {
        return actionEffect.getEffects();
    }
    // 委托executor
    public Map<Effect, Integer> execute(EntitySnapshot actor, EntitySnapshot target) {
        Map<Effect, Integer> effects = new HashMap<>();
        for(Effect effect : getEffects()) {
            int amount = effect.calculator().calculate(actor, target);
            effects.put(effect, amount);
        }
        return Map.copyOf(effects);
    }
}