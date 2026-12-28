package entity.sofia;

import java.util.List;
import java.util.ArrayList;
import java.util.Map;

import asset.card.DeckOld;
import asset.definition.ActionDefinition;
import asset.definition.Item;
import asset.equipment.EquipmentSet;
import asset.inventory.Inventory;
import asset.inventory.Inventory.ItemInfo;
import asset.inventory.InventoryEntry;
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
    private int STA;
    public SofiaBehavior(ConsoleInput input) {
        this.input = input;

    }
    @Override
    public SofiaBehavior setName(String name) {
        this.name = name;
        return this;
    }

    @Override
    public SofiaBehavior setSTA(int STA) {
        this.STA = STA;
        return this;
    }

    @Override
    public CombatOption selectCombatOption() throws IOException {
        this.input.setName(this.name);
        return input.selectCombatOption();
    };
    @Override
    public ActionDefinition selectAction(DeckOld deck) throws IOException {
        this.input.setName(this.name);
        ActionDefinition selected = this.input.selectCard(deck.getHands());
        if(STA < selected.cost()) {
            return null;
        }
        deck.use(selected);
        return selected;
    };
    @Override
    public InventoryEntry selectItem(Inventory inventory) throws IOException {
        this.input.setName(this.name);
        return this.input.selectItem(inventory);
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