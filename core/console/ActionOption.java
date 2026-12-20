package console;

import action.Actions;
import action.Action;

public enum ActionOption{
    COMMON_ATTACK("1", Actions.COMMON_ATTACK),
    HEAVY_ATTACK("2", Actions.HEAVY_ATTACK),
    HEALING("3", Actions.HEALING),
    GOD_BLESSING("4", Actions.GOD_BLESSING),
    GAIN_SHIELD("5", Actions.GAIN_SHIELD),
    GOD_PUNISHMENT("6", Actions.GOD_PUNISHMENT);

    private final String id;
    private final Action action;

    ActionOption(String id, Action action) {
        this.id = id;
        this.action = action;
    }
    public String getId() {
        return id;
    }
    public Action getAction() {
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