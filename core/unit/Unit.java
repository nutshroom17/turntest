package unit;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import asset.definition.ActionDefinition;
import effect.Effect.EffectType;
import entity.data.EntityPreset;
import entity.data.EntitySnapshot;
import entity.data.EntityStats;
import unit.StatRequest;

import unit.UnitInfo.*;


public abstract class Unit {
    private final String name;
    private final UnitStats stats;

    protected Unit(String name, UnitPreset preset) {
        this.name = name;
        this.stats = new UnitStats(preset);
    }

    public abstract void onTurnStart();

    public abstract void onBattleStart();

    public abstract void onTurnEnd();

    public abstract ActionDefinition selectCard();

    public abstract UnitSnapshot takeSnapshot();

    public final StatsSnapshot statsSnapshot() {
        return stats.takeSnapshot();
    }

    public final StatContext respond(EffectType type, int amount) {
        return stats.apply(type, amount);
    }

    public final boolean isDead() {
        return stats.getHP() == 0;
    };

}
