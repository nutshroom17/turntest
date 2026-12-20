package action;

import action.ActionEffect.EffectType;
import action.ActionEffect.Recipient;

public record Effect(
    int amount,
    int range,
    EffectType type,
    Recipient recipient
) {}