package unit;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import asset.card.Deck;
import asset.definition.ActionDefinition;
import effect.EffectType;
import entity.data.EntityPreset;
import entity.data.EntitySnapshot;
import entity.data.EntityStats;
import unit.StatRequest;

import unit.UnitInfo.*;
import unit.component.ActionPoint;
import unit.component.HealthComponent;


public class Unit {
    private String name;
    private ActionPoint actionPoint;
    private Deck deck;
    private final Map<Class<? extends UnitComponent>, UnitComponent> components;

    public Unit(String name, UnitPreset preset) {
        this.name = name;
        this.components = new HashMap<>();
    }

    public void onBattleStart(){
        components.forEach((type, component) -> {
            component.onBattleStart();
        });
    };

    public void onTurnStart(){
        components.forEach((type, component) -> {
            component.onTurnStart();
        });
    };

    public void onTurnEnd(){
        components.forEach((type, component) -> {
            component.onTurnEnd();
        });
    };

    public void onBattleEnd(){
        components.forEach((type, component) -> {
            component.onBattleEnd();
        });
    };

    public boolean addComponent(UnitComponent component) {
        // 组件在时无法加入
        if(findComponent(component.getClass()).isPresent()) {
            return false;
        }
        components.put(component.getClass(), component);
        return true;
    }

    public <T extends UnitComponent> Optional<T> findComponent(Class<T> type) {
        // 查找是否有该组件
        return Optional.ofNullable(
            type.cast(components.get(type))
        );
    }


    public ActionDefinition selectCard(){
        return null;
    };

    public UnitSnapshot takeSnapshot(){
        return null;
    };

    // public StatsSnapshot statsSnapshot() {
    //     return stats.takeSnapshot();
    // }

    // public UnitContext respond(EffectType type, int amount) {
    //     return stats.apply(type, amount);
    // }

    public boolean isDead() {
        HealthComponent health = findComponent(HealthComponent.class).orElse(null);
        if(health == null) {
            return true;
        }
        return health.HP() == 0;
    };

}
