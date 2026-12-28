package entity;

import console.CombatOption;

import java.io.IOException;
import java.util.List;

import asset.card.DeckOld;
import asset.definition.ActionDefinition;
import asset.definition.Item;
import asset.equipment.EquipmentSet;
import asset.inventory.Inventory;
import asset.inventory.InventoryEntry;

public interface Behavior {
    Behavior setName(String name);
    Behavior setSTA(int STA);
    CombatOption selectCombatOption() throws IOException ;
    ActionDefinition selectAction(DeckOld deck) throws IOException;
    InventoryEntry selectItem(Inventory inventory) throws IOException;
    List<Entity> selectTargetFrom(List<Entity> entities, String type);
}