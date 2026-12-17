package action;

import action.ActionEffect.EffectType;
import action.ActionEffect.Recipient;

public record Effect(
    int amount,
    EffectType type,
    Recipient recipient
) {}