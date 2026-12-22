package entity;

import java.io.IOException;

import action.Action;
import behavior.Behavior;
import card.Deck;
import equipment.Equipment;
import equipment.EquipmentSet;
import equipment.Equipment.EquipmentSlot;
import entity.stats.BonusStats;

public class Sofia extends Entity {
    private EquipmentSet equipmentSet;
    public Sofia(String name, EntityPreset preset, Behavior behavior) {
        super(name, preset, behavior);
        this.equipmentSet = new EquipmentSet();
    }

    @Override
    public Action selectAction() throws IOException {
        // 每次行动重新组建手牌
        Deck deck = buildDeck();
        // 传入临时卡组
        return getBehavior().selectAction(deck);
    }

    // 构建临时卡组
    private Deck buildDeck() {
        Deck deck = new Deck();
        this.equipmentSet.addCardsTo(deck);
        return deck;
    }

    // 委托equipmentSet
    public Equipment equip(Equipment equipment) {
        Equipment equiped = equipmentSet.equip(equipment);
        // 穿上装备重新计算属性
        resetBonusStats(equipmentSet.getBonusStats());
        // 测试用log
        System.out.println(equipment.getName());
        System.out.println(equipmentSet.getBonusStats());
        return equiped;
    }

    public Equipment unequip(EquipmentSlot slot) {
        Equipment unequiped = equipmentSet.unequip(slot);
        // 卸下装备重新计算属性
        resetBonusStats(equipmentSet.getBonusStats());
        return unequiped;
    }
    
    public Equipment getEquipment(EquipmentSlot slot) {
        return equipmentSet.getEquipment(slot);
    }
    public boolean isEquipped(EquipmentSlot slot) {
        return equipmentSet.isEquipped(slot);
    }

    // @Override
    // public int getMaxHP() {
    //     return super.getMaxHP() + equipmentSet.getBonusStats().bonusHP();
    // }

    // @Override
    // public int getATK() {
    //     return super.getATK() + equipmentSet.getBonusStats().bonusATK();
    // }

    // @Override
    // public int getSHD() {
    //     // 今后要不要区分临时盾和半永久盾？
    //     return super.getSHD() + equipmentSet.getBonusStats().bonusSHD();
    // }
}