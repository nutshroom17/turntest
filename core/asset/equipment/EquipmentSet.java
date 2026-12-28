package asset.equipment;

import java.util.Map;
import java.util.Objects;

import asset.card.Deck;
import asset.card.DeckOld;
import asset.card.DeckRule;
import asset.definition.ActionDefinition;
import asset.equipment.Equipment;
import asset.equipment.Equipment.EquipmentSlot;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;

import entity.sofia.BonusStats;

public class EquipmentSet {

    private final Map<EquipmentSlot, Equipment> equipped = new EnumMap<>(EquipmentSlot.class);

    public Equipment equip(Equipment equipment) {
        Objects.requireNonNull(equipment);
        // map put后返回旧的已存在的value型
        return equipped.put(equipment.getSlot(), equipment);
    }

    public Equipment unequip(EquipmentSlot slot) {
        return equipped.remove(slot);
    }

    public Equipment getEquipment(EquipmentSlot slot) {
        return equipped.get(slot);
    }

    public boolean isEquipped(EquipmentSlot slot) {
        return equipped.containsKey(slot);
    }

    public List<ActionDefinition> getEquipmentCards() {
        List<ActionDefinition> result = new ArrayList<>();
        equipped.forEach((slot, equipment) -> {
            result.addAll(equipment.getCards());
        });
        
        return List.copyOf(result);
    }

    public BonusStats getBonusStats() {
        int totalHP = 0;
        int totalATK = 0;
        int totalSHD = 0;
        for (Equipment equipment : equipped.values()) {
            totalHP += equipment.getStats().bonusHP();
            totalATK += equipment.getStats().bonusATK();
            totalSHD += equipment.getStats().bonusSHD();
        }
        return new BonusStats(totalHP, totalATK, totalSHD);
    }
}