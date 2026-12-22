package asset.definition;

public sealed interface Item permits ItemDefinition, EquipmentDefinition {
    String id();
    String name();
}