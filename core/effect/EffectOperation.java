package effect;

import java.util.ArrayList;
import java.util.List;

import unit.UnitContext;
import unit.StatRequest;
import unit.Unit;

@FunctionalInterface
public interface EffectOperation {
    List<StatRequest> resolve(Unit unit, int amount);
}

