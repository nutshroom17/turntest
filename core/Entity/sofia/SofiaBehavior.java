package entity.sofia;

import java.util.List;
import java.util.ArrayList;
import java.util.Map;

import asset.card.Deck;
import asset.definition.ActionDefinition;
import asset.definition.Item;
import asset.equipment.EquipmentSet;
import asset.item.ItemInventory;
import asset.item.ItemInventory.ItemInfo;
import asset.item.Items;

import java.util.EnumMap;

import console.ConsoleInput;
import console.CombatOption;
import entity.Behavior;
import entity.Entity;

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
    public ActionDefinition selectAction(Deck deck) throws IOException {
        this.input.setName(this.name);
        List<ActionDefinition> hands = deck.draw(10);
        return this.input.selectCard(hands);
    };
    @Override
    public Item selectItem(ItemInventory inventory) throws IOException {
        this.input.setName(this.name);
        Map<Integer, ItemInfo> items = inventory.showStackInfo();
        return this.input.selectItem(items);
    }
    @Override
    public List<Entity> selectTargetFrom(List<Entity> entities, String type) {
        List<Entity> targets = new ArrayList<>();
        for(Entity target : entities) {
            if(!target.getType().equals(type) && !target.isDead()) {
                targets.add(target);
            }
        }
        return List.copyOf(targets);
    }
    
}