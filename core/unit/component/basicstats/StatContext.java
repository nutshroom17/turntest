package unit.component.basicstats;

import unit.StatOperationType;
import unit.UnitContext;

public record StatContext(
        StatOperationType type,
        int amount
    ) implements UnitContext {}