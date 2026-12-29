package unit;

import java.util.List;

import effect.Effect.EffectType;

public record StatContext(
        EffectType type,
        List<StatRequest> requests
    ) {}