package unit;

public class UnitInfo {
    public record UnitSnapshot(
        String name,
        String type,
        StatsSnapshot statsInfo,
        APSnapshot APInfo
    ) {}

    public record StatsSnapshot(
        int HP,
        int ATK,
        int SHD,
        int MaxHP
    ) {}

    public record APSnapshot(
        int AP,
        int MaxAP
    ) {}
}
