package unit.component.actionpoint;

import unit.UnitContext;

public record APContext(
    int before,
    int after
) implements UnitContext {}