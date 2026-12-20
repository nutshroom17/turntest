package action;

import java.util.Objects;

import action.ActionEffect.EffectType;
import action.ActionEffect.Recipient;

public record Effect(
    ActionCalculator calculator,
    int range,
    int times,
    EffectType type,
    Recipient recipient
) {
    public Effect {
        if (range <= 0 || times <= 0) {
            throw new IllegalArgumentException("Invalid effect.");
        }
        //如果传入的对象为null，抛出空指针异常，否则原样返回
        Objects.requireNonNull(calculator);
        Objects.requireNonNull(type);
        Objects.requireNonNull(recipient);
    }
}