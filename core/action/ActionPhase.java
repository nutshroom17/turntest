package action;

import combat.CombatPhase;

public enum ActionPhase{
    COMMON_ATTACK("1"),
    HEAVY_ATTACK("2"),
    HEALING("3"),
    GOD_BLESSING("4");


    private final String text;
    ActionPhase(String text) {
        this.text = text;
    }
    public String getText() {
        return text;
    }

    public static ActionPhase getByText(String text) {
        for (ActionPhase phase : ActionPhase.values()) {
            if (phase.text.equals(text)) {
                return phase;
            }
        }
        return null;
    }
}