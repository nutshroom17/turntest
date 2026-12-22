package entity;

import console.CombatOption;

import java.io.IOException;
import java.util.List;

import asset.card.Deck;
import asset.definition.ActionDefinition;
import asset.definition.Item;
import asset.equipment.EquipmentSet;
import asset.inventory.Inventory;
import asset.inventory.InventoryEnrty;

public interface Behavior {
    Behavior setName(String name);
    CombatOption selectCombatOption() throws IOException ;
    ActionDefinition selectAction(Deck deck) throws IOException;
    InventoryEnrty selectItem(Inventory inventory) throws IOException;
    List<Entity> selectTargetFrom(List<Entity> entities, String type);
}