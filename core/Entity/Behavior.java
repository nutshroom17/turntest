package entity;

import console.CombatOption;
import equipment.EquipmentSet;

import java.io.IOException;
import java.util.List;

import action.Action;
import card.Deck;

public interface Behavior {
    Behavior setName(String name);
    CombatOption selectCombatOption() throws IOException ;
    Action selectAction(Deck deck) throws IOException;
    List<Entity> selectTargetFrom(List<Entity> entities, Action action, String type);
}