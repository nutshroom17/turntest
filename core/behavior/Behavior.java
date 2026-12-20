package behavior;

import console.CombatOption;
import entity.Entity;

import java.io.IOException;
import java.util.List;

import action.Action;

public interface Behavior {
    Behavior setName(String name);
    CombatOption selectCombatOption() throws IOException ;
    Action selectAction() throws IOException;
    List<Entity> selectTargetFrom(List<Entity> entities, Action action, String type);
}