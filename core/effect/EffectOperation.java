package effect;

import java.util.ArrayList;
import java.util.List;

import unit.Unit;
import unit.component.basicstats.StatContext;

@FunctionalInterface
public interface EffectOperation {
    List<StatContext> resolve(Unit unit, int amount);
}

