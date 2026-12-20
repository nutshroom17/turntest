package behavior;

import java.util.List;
import java.util.ArrayList;

import console.ConsoleInput;
import deck.Deck;
import console.CombatOption;
import action.Action;

import entity.Entity;

import java.io.IOException;

public class PlayerBehavior implements Behavior {
    private final ConsoleInput input;
    private final Deck deck;
    private String name;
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