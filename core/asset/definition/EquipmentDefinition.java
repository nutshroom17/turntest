package asset.definition;

import java.util.List;
import java.util.Objects;

import asset.equipment.Equipment.EquipmentSlot;
import effect.Effect;
import entity.sofia.BonusStats;

public record EquipmentDefinition (
    String id,
    String name,
    EquipmentSlot slot,
    List<Integer> socketStats,
    BonusStats stats,
    Effect equipmenEffect

) implements Card,Item {
    
    public EquipmentDefinition {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Invalid equipment id");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Invalid equipment name");
        Objects.requireNonNull(slot);
        socketStats = List.copyOf(socketStats);
    }
}