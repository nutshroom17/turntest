package entity.enemy;

import java.util.List;

import asset.action.Actions;
import asset.card.DeckOld;
import asset.definition.ActionDefinition;
import asset.definition.Item;
import asset.equipment.EquipmentSet;
import asset.inventory.Inventory;
import asset.inventory.InventoryEntry;

import java.util.ArrayList;

import console.ConsoleInput;
import console.CombatOption;
import entity.Behavior;
import entity.Entity;

import java.io.IOException;

public class EnemyBehavior implements Behavior {
    private String name;
    private int STA;
    private int offset;
    public EnemyBehavior() {
    }
    @Override
    public EnemyBehavior setName(String name) {
        this.name = name;
        return this;
    }
    @Override
    public EnemyBehavior setSTA(int STA) {
        this.STA = STA;
        return this;
    }
    @Override
    public ActionDefinition selectAction(DeckOld deck) throws IOException {
        offset++;
        if(offset == 1) {
            return Actions.COMMON_ATTACK;
        } else {
            offset = 0;
            return null;
        }
        
    };

    @Override
    public InventoryEntry selectItem(Inventory inventory) {
        return null;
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