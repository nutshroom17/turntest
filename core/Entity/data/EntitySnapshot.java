package entity.data;

public record EntitySnapshot(
    String name,
    String type,
    int HP,
    int ATK,
    int SHD,
    String spawn,
    int MaxHP,
    int STA
) {
    public EntitySnapshot(
        String name,
        String type,
        int HP,
        int ATK,
        int SHD,
        String spawn,
        int MaxHP
    ) {
        this(name, type, HP, ATK, SHD, spawn, MaxHP, 0);
    }
}