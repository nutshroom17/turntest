package behavior;

import console.CombatOption;
import action.Action;

public interface Behavior {
    void setName(String name);
    CombatOption selectCombatOption();
    Action selectAction();
}