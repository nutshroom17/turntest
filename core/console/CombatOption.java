package console;

public enum CombatOption{
    BATTLE("1"),
    ITEM("2");

    private final String text;
    CombatOption(String text) {
        this.text = text;
    }
    public String getText() {
        return text;
    }
    public static CombatOption getByText(String text) {
        for (CombatOption phase : CombatOption.values()) {
            if (phase.text.equals(text)) {
                return phase;
            }
        }
        return null;
    }
}