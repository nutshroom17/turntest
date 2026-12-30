package effect;

import java.util.ArrayList;
import java.util.List;

import combat.Result.EffectResult;
import unit.StatOperationType;
import unit.Unit;
import unit.component.basicstats.StatContext;
import unit.component.basicstats.health.Health;
import unit.component.basicstats.health.HealthEffects;
import unit.component.basicstats.shield.Shield;
import unit.component.basicstats.shield.ShieldEffects;

public enum EffectType {
    DAMAGE(
        "damage",
        HealthEffects.DAMAGE
    ),

    HEALING(
        "healing",
        HealthEffects.HEALING
    ),

    GAIN_SHD(
        "gain shield",
        ShieldEffects.GAIN_SHD
    );

    private final String displayName;
    private final EffectOperation operation;

    EffectType(String displayName, EffectOperation operation) {
        this.displayName = displayName;
        this.operation = operation;
    }

    public String displayName() {
        return displayName;
    }

    public List<StatContext> resolve(Unit unit, int amount) {
        return operation.resolve(unit, amount);
    }
}