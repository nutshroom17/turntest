package entity.sofia;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import asset.card.Deck;
import asset.definition.ActionDefinition;
import asset.definition.Item;
import asset.equipment.Equipment;
import asset.equipment.EquipmentSet;
import asset.equipment.Equipment.EquipmentSlot;
import asset.item.ItemInventory;
import asset.item.ItemStack;
import entity.Behavior;
import entity.Entity;
import entity.data.EntityPreset;

public class Sofia extends Entity {
    private EquipmentSet equipmentSet;
    private Deck deck;
    // 暂时没有区分战斗状态与非战斗状态
    private ItemInventory inventory;
    public Sofia(String name, EntityPreset preset, Behavior behavior) {
        super(name, preset, behavior);
        this.equipmentSet = new EquipmentSet();
        this.deck = new Deck();
        this.inventory = new ItemInventory();
        // 初始化装备卡槽加入卡组
        this.equipmentSet.addCardsTo(deck);
    }

    @Override
    public ActionDefinition selectAction() throws IOException {
        return getBehavior().selectAction(deck);
    }

    public void addItem(Item item, int quantity) {
        inventory.add(item, quantity);
    }

    public void removeItem(Item item, int quantity) {
       inventory.remove(item, quantity);
    }

    public void addCard(ActionDefinition card) {
        this.deck.add(card);
    }

    public void removeCard(ActionDefinition card) {
        this.deck.remove(card);
    }

    @Override
    public void recover() {
        super.recover();
        this.deck.buildDrawPile();;
    }
    public Item selectItem() throws IOException {
        Item item = super.getBehavior().selectItem(inventory);
        removeItem(item, 1);
        return item;
    }
    // 委托equipmentSet
    public Equipment equip(Equipment equipment) {
        Equipment replaced = equipmentSet.equip(equipment);
        // 穿上装备重新计算属性
        resetBonusStats(equipmentSet.getBonusStats());
        // 重复穿戴同一装备时不重置绑定
        if (equipmentSet.getEquipment(equipment.getSlot()) == equipment) {
            return null;
        }
        // 替换掉的解绑
        if (replaced != null) {
            replaced.unbindDeck();
        }
        // 后续监听卡槽插拔
        equipment.bindDeck(deck);
        // 测试用log
        System.out.println(equipment.getName());
        System.out.println(equipmentSet.getBonusStats());
        return replaced;
    }

    public Equipment unequip(EquipmentSlot slot) {
        Equipment unequiped = equipmentSet.unequip(slot);
        // 卸下装备重新计算属性
        resetBonusStats(equipmentSet.getBonusStats());
        // 解绑卡组
        if(unequiped != null) {
            unequiped.unbindDeck();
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