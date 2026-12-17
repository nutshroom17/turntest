package combat;

import combat.ActionEffect.EffectType;
import combat.ActionEffect.Recipient;

public record Effect(
    int amount,
    EffectType type,
    Recipient recipient
) {}