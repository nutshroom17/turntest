package console;

import action.Actions;
import action.Action;

public enum ActionOption{
    COMMON_ATTACK("1", Actions.COMMON_ATTACK),
    HEAVY_ATTACK("2", Actions.HEAVY_ATTACK),
    HEALING("3", Actions.HEALING),
    GOD_BLESSING("4", Actions.GOD_BLESSING);

    private final String text;
    private final Action action;

    ActionOption(String text, Action action) {
        this.text = text;
        this.action = action;
    }
    public String getText() {
        return text;
    }
    public Action getAction() {
        return action;
    }
    public static ActionOption getByText(String text) {
        for (ActionOption option : ActionOption.values()) {
            if (option.text.equals(text)) {
                return option;
            }
        }
        return null;
    }
}