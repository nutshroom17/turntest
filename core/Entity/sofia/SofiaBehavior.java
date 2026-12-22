package entity.sofia;

import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.EnumMap;

import console.ConsoleInput;
import console.CombatOption;
import action.Action;
import card.Deck;
import entity.Behavior;
import entity.Entity;
import equipment.EquipmentSet;

import java.io.IOException;

public class SofiaBehavior implements Behavior {
    private final ConsoleInput input;
    private String name;
    public SofiaBehavior(ConsoleInput input) {
        this.input = input;

    }
    @Override
    public SofiaBehavior setName(String name) {
        this.name = name;
        return this;
    }

    @Override
    public CombatOption selectCombatOption() throws IOException {
        this.input.setName(this.name);
        return input.selectCombatOption();
    };
    @Override
    public Action selectAction(Deck deck) throws IOException {
        this.input.setName(this.name);
        List<Action> hands = deck.draw(10);
        return this.input.selectCard(hands);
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