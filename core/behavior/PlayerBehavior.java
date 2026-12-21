package behavior;

import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.EnumMap;

import console.ConsoleInput;
import console.CombatOption;
import action.Action;
import card.Deck;
import entity.Entity;
import equipment.EquipmentSet;

import java.io.IOException;

public class PlayerBehavior implements Behavior {
    private final ConsoleInput input;
    private Deck deck;
    private String name;
    private List<Action> equipmentCards;
    public PlayerBehavior(ConsoleInput input) {
        this.input = input;
        this.deck = new Deck();
    }
    @Override
    public PlayerBehavior setName(String name) {
        this.name = name;
        return this;
    }
    @Override
    public PlayerBehavior setDeck(Deck deck) {
        this.deck = deck;
        return this;
    }

    @Override
    public CombatOption selectCombatOption() throws IOException {
        this.input.setName(this.name);
        return input.selectCombatOption();
    };
    @Override
    public Action selectAction() throws IOException {
        this.input.setName(this.name);
        List<Action> hands = deck.draw(3);
        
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