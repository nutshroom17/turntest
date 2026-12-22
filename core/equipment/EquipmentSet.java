package equipment;

import java.util.Map;
import java.util.Objects;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;

import equipment.Equipment;
import equipment.Equipment.EquipmentSlot;
import action.Action;
import card.Deck;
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

    public void addCardsTo(Deck deck) {
        equipped.forEach((slot, equipment) -> {
            for(Action card : equipment.getCards()) {
                equipment.setBundDeck(deck);
                deck.add(card);
            }
        });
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