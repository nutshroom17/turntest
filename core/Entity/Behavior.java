package entity;

import console.CombatOption;

import java.io.IOException;
import java.util.List;

import asset.card.Deck;
import asset.definition.ActionDefinition;
import asset.definition.Item;
import asset.equipment.EquipmentSet;
import asset.item.ItemInventory;

public interface Behavior {
    Behavior setName(String name);
    CombatOption selectCombatOption() throws IOException ;
    ActionDefinition selectAction(Deck deck) throws IOException;
    Item selectItem(ItemInventory inventory) throws IOException;
    List<Entity> selectTargetFrom(List<Entity> entities, String type);
}