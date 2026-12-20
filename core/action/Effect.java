package action;

import action.ActionEffect.EffectType;
import action.ActionEffect.Recipient;

public record Effect(
    ActionCalculator calculator,
    int range,
    int times,
    EffectType type,
    Recipient recipient
) {}