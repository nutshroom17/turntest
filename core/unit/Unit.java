package unit;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import asset.card.CardZone;
import asset.card.Deck;
import asset.card.DeckRule;
import asset.definition.SkillDefinition;

import unit.UnitInfo.*;
import unit.component.basicstats.health.Health;
import unit.component.combatbehavior.CombatBehavior;
import unit.component.deckcomponent.DeckComponent;
import unit.component.intent.EndTurnIntent;
import unit.component.intent.SkillIntent;

public class Unit {
    private String name;
    private final Map<Class<? extends UnitComponent>, UnitComponent> components;

    public Unit(String name, UnitPreset preset) {
        this.name = name;
        this.components = new HashMap<>();
        addComponent(new Health(preset));
    }

    public List<UnitContext> onBattleStart(){
        List<UnitContext> contexts = new ArrayList<>();
        components.forEach((type, component) -> {
            contexts.addAll(component.onBattleStart());
        });
        return List.copyOf(contexts);
    }

    public List<UnitContext> onTurnStart(){
        List<UnitContext> contexts = new ArrayList<>();
        components.forEach((type, component) -> {
            contexts.addAll(component.onTurnStart());
        });
        return List.copyOf(contexts);
    }

    public List<UnitContext> onTurnEnd(){
        List<UnitContext> contexts = new ArrayList<>();
        components.forEach((type, component) -> {
            contexts.addAll(component.onTurnEnd());
        });
        return List.copyOf(contexts);
    }

    public List<UnitContext> onBattleEnd(){
        List<UnitContext> contexts = new ArrayList<>();
        components.forEach((type, component) -> {
            contexts.addAll(component.onBattleEnd());
        });
        return List.copyOf(contexts);
    }

    public SkillIntent selectSkill() throws IOException {
        return findComponent(CombatBehavior.class)
        .map(behavior -> behavior.selectSkill(this))
        .orElse(new EndTurnIntent());
    };

    public boolean addComponent(UnitComponent component) {
        // 组件在时无法加入
        // 返回内部同键值的value
        return components.putIfAbsent(component.getClass(), component) == null;
    }

    public <T extends UnitComponent> Optional<T> findComponent(Class<T> type) {
        // 查找是否有该组件
        return Optional.ofNullable(
            type.cast(components.get(type))
        );
    }

    public UnitSnapshot takeSnapshot(){
        return null;
    };

    // public UnitContext respond(EffectType type, int amount) {
    //     return stats.apply(type, amount);
    // }

    public boolean isDead() {
        Health health = findComponent(Health.class).orElse(null);
        if(health == null) {
            return true;
        }
        return health.HP() == 0;
    };

    public String getName() {
        return name;
    }
}
