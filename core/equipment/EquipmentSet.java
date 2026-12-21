package equipment;

import java.util.Map;
import java.util.Objects;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;

import equipment.Equipment;
import equipment.Equipment.*;
import action.Action;
import card.Deck;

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

    public void addCardsTo(Deck deck) {
        equipped.forEach((slot, equepment) -> {
            for(Action card : equepment.getCards()) {
                deck.add(card);
            }
        });
    }

    public EquipmentStats getBonusStats() {
        int totalHP = 0;
        int totalATK = 0;
        int totalSHD = 0;
        for (Equipment equipment : equipped.values()) {
            totalHP += equipment.getStats().bonusHP();
            totalATK += equipment.getStats().bonusATK();
            totalSHD += equipment.getStats().bonusSHD();
        }
        return new EquipmentStats(totalHP, totalATK, totalSHD);
    }
    public int getBonusATK() {
        int total = 0;
        for (Equipment equipment : equipped.values()) {
            total += equipment.getStats().bonusATK();
        }
        return total;
    }
    public int getBonusSHD() {
        int total = 0;
        for (Equipment equipment : equipped.values()) {
            total += equipment.getStats().bonusSHD();
        }
        return total;
    }
}