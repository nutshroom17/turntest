package asset.definition;

import java.util.Objects;

import effect.EffectInfo;

public record ActionDefinition (
    String id,
    String name,
    int level,
    int cost,
    EffectInfo actionEffect

) implements Card {
    
    // 构造器隐式拥有与组件相同的参数
    public ActionDefinition {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Invalid id");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Invalid name");
        }
        //如果传入的对象为null，抛出空指针异常，否则原样返回
        Objects.requireNonNull(actionEffect);
    }
    
}