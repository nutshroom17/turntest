package unit.component.basicstats.shield;

import java.util.List;

import effect.EffectOperation;
import unit.StatOperationType;
import unit.component.basicstats.StatContext;
import unit.component.basicstats.health.Health;

public class ShieldEffects {

    public static final EffectOperation GAIN_SHD = (unit, amount) -> unit.findComponent(Shield.class)
        .map(
            shield -> List.of(
                new StatContext(
                    StatOperationType.GAIN_SHD,
                    shield.gain(amount)
                )
            )
        ).orElseGet(List::of);
}