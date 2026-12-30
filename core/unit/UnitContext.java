package unit;

import java.util.List;

import effect.EffectType;

public record UnitContext(
        EffectType type,
        List<StatRequest> requests
    ) {}