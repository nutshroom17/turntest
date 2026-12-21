package entity;

import java.io.IOException;

import action.Action;
import behavior.Behavior;
import card.Deck;
import equipment.Equipment;
import equipment.EquipmentSet;
import equipment.Equipment.EquipmentSlot;

public class Sofia extends Entity {
    private Behavior behavior;
    private EquipmentSet equipmentSet;
    public Sofia(String name, EntityPreset preset, Behavior behavior) {
        super(name, preset, behavior);
        this.equipmentSet = new EquipmentSet();
        this.behavior = behavior.setName(name);
    }

    @Override
    public Action selectAction() throws IOException {
        // 每次行动重新组建手牌
        Deck deck = buildDeck();
        // 传入临时卡组
        return this.behavior.selectAction(deck);
    }

    // 构建临时卡组
    private Deck buildDeck() {
        Deck deck = new Deck();
        this.equipmentSet.addCardsTo(deck);
        return deck;
    }

    // 委托equipmentSet
    public Equipment equip(Equipment equipment) {
        return equipmentSet.equip(equipment);
    }
    public Equipment unequip(EquipmentSlot slot) {
        return equipmentSet.unequip(slot);
    }
    public Equipment getEquipment(EquipmentSlot slot) {
        return equipmentSet.getEquipment(slot);
    }
    public boolean isEquipped(EquipmentSlot slot) {
        return equipmentSet.isEquipped(slot);
    }
}