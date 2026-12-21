package behavior;

import java.util.List;
import java.util.ArrayList;

import console.ConsoleInput;
import console.CombatOption;
import action.Action;
import action.Actions;
import card.Deck;
import entity.Entity;
import equipment.EquipmentSet;

import java.io.IOException;

public class EnemyBehavior implements Behavior {
    private String name;
    public EnemyBehavior() {
    }
    @Override
    public EnemyBehavior setName(String name) {
        this.name = name;
        return this;
    }
    @Override
    public EnemyBehavior setDeck(Deck deck) {
        return this;
    }
    @Override
    public CombatOption selectCombatOption() {
        return CombatOption.BATTLE;
    };
    @Override
    public Action selectAction() throws IOException {
        return Actions.COMMON_ATTACK;
    };
    @Override
    public List<Entity> selectTargetFrom(List<Entity> entities, Action action, String type) {
        List<Entity> targets = new ArrayList<>();
        for(Entity target : entities) {
            if(!target.getType().equals(type) && !target.isDead()) {
                targets.add(target);
            }
        }
        return List.copyOf(targets);
    }
}