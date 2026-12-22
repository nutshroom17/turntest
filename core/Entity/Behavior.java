package entity;

import console.CombatOption;

import java.io.IOException;
import java.util.List;

import asset.card.Deck;
import asset.definition.ActionDefinition;
import asset.equipment.EquipmentSet;

public interface Behavior {
    Behavior setName(String name);
    CombatOption selectCombatOption() throws IOException ;
    ActionDefinition selectAction(Deck deck) throws IOException;
    List<Entity> selectTargetFrom(List<Entity> entities, ActionDefinition action, String type);
}