package console;

public enum CombatOption{
    BATTLE("1", "fight it!"),
    ITEM("2", "use item."),
    SKIP("3", "skip.");

    private final String id;
    private final String name;
    CombatOption(String id, String name) {
        this.id = id;
        this.name = name;
    }
    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public static CombatOption getByText(String id) {
        for (CombatOption phase : CombatOption.values()) {
            if (phase.id.equals(id)) {
                return phase;
            }
        }
        return null;
    }
}