package combat;

public enum CombatPhase{
    BATTLE("1"),
    ITEM("2");

    private final String text;
    CombatPhase(String text) {
        this.text = text;
    }
    public String getText() {
        return text;
    }
    public static CombatPhase getByText(String text) {
        for (CombatPhase phase : CombatPhase.values()) {
            if (phase.text.equals(text)) {
                return phase;
            }
        }
        return null;
    }
}