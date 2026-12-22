package entity.sofia;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import action.Action;
import card.Deck;
import equipment.Equipment;
import equipment.EquipmentSet;
import equipment.Equipment.EquipmentSlot;
import entity.Behavior;
import entity.Entity;
import entity.data.EntityPreset;

public class Sofia extends Entity {
    private EquipmentSet equipmentSet;
    private Deck deck;
    public Sofia(String name, EntityPreset preset, Behavior behavior) {
        super(name, preset, behavior);
        this.equipmentSet = new EquipmentSet();
        this.deck = new Deck();
        // 初始化装备卡槽加入卡组
        this.equipmentSet.addCardsTo(deck);
    }

    @Override
    public Action selectAction() throws IOException {
        return getBehavior().selectAction(deck);
    }

    public void addCard(Action card) {
        this.deck.add(card);
    }

    public void removeCard(Action card) {
        this.deck.remove(card);
    }

    @Override
    public void recover() {
        super.recover();
        this.deck.buildDrawPile();;
    }

    // 委托equipmentSet
    public Equipment equip(Equipment equipment) {
        Equipment replaced = equipmentSet.equip(equipment);
        // 穿上装备重新计算属性
        resetBonusStats(equipmentSet.getBonusStats());
        // 若是已经插卡的装备，适配卡组
        equipment.addCardTo(deck);
        // 后续监听卡槽插拔
        equipment.setBundDeck(deck);
        if (replaced != null) {
            replaced.removeCardFrom(deck);
        }
        // 测试用log
        System.out.println(equipment.getName());
        System.out.println(equipmentSet.getBonusStats());
        return replaced;
    }

    public Equipment unequip(EquipmentSlot slot) {
        Equipment unequiped = equipmentSet.unequip(slot);
        // 卸下装备重新计算属性
        resetBonusStats(equipmentSet.getBonusStats());
        // 若是已经插卡的装备，适配卡组
        if(unequiped != null) {
            unequiped.removeCardFrom(deck);
        }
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