package console;

import asset.action.Actions;
import asset.definition.ActionDefinition;

public enum ActionOption{
    COMMON_ATTACK("1", Actions.COMMON_ATTACK),
    HEAVY_ATTACK("2", Actions.HEAVY_ATTACK),
    HEALING("3", Actions.HEALING),
    GOD_BLESSING("4", Actions.GOD_BLESSING),
    GAIN_SHIELD("5", Actions.GAIN_SHIELD),
    GOD_PUNISHMENT("6", Actions.GOD_PUNISHMENT);

    private final String id;
    private final ActionDefinition action;

    ActionOption(String id, ActionDefinition action) {
        this.id = id;
        this.action = action;
    }
    public String getId() {
        return id;
    }
    public ActionDefinition getAction() {
        return action;
    }
    public static ActionOption getById(String id) {
        for (ActionOption option : ActionOption.values()) {
            if (option.id.equals(id)) {
                return option;
            }
        }
        return null;
    }
}