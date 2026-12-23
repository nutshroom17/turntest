package entity.sofia;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import asset.card.Deck;
import asset.definition.ActionDefinition;
import asset.definition.Item;
import asset.definition.ItemDefinition;
import asset.equipment.Equipment;
import asset.equipment.EquipmentSet;
import asset.equipment.Equipment.EquipmentSlot;
import asset.inventory.Inventory;
import asset.inventory.InventoryEntry;
import asset.item.ItemStack;
import asset.item.Items;
import entity.Behavior;
import entity.Entity;
import entity.data.EntityPreset;

public class Sofia extends Entity {
    private EquipmentSet equipmentSet;
    private Deck deck;
    // 證よ慮豐｡譛牙玄蛻�謌俶沫迥ｶ諤∽ｸ朱撼謌俶沫迥ｶ諤�
    private Inventory inventory;
    public Sofia(String name, EntityPreset preset, Behavior behavior) {
        super(name, preset, behavior);
        this.equipmentSet = new EquipmentSet();
        this.deck = new Deck();
        this.inventory = new Inventory();
        // 蛻晏ｧ句喧陬�螟�蜊｡讒ｽ蜉�蜈･蜊｡扈�
        this.equipmentSet.addCardsTo(deck);
    }

    @Override
    public ActionDefinition selectAction() throws IOException {
        return getBehavior().selectAction(deck);
    }

    // 蟋疲汚閭悟桁
    public void addToInventory(InventoryEntry item) {
        inventory.add(item);
    }
    public void addItem(ItemDefinition item, int quantity) {
        inventory.add(item, quantity);
    }
    public void addItemById(String id, int quantity) {
        addItem(Items.getById(id), quantity);
    }
    // 閾ｪ蜉ｨ謇｣髯､譌ｶ菴ｿ逕ｨ�ｼ�
    public void removeItem(ItemDefinition item, int quantity) {
       inventory.remove(item, quantity);
    }

    // 蟋疲汚蜊｡扈�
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

    public InventoryEntry selectItem() throws IOException {
        InventoryEntry enrty = super.getBehavior().selectItem(inventory);
        inventory.removeOne(enrty);
        return enrty;
    }

    // 委托equipmentSet
    public Equipment equip(Equipment equipment) {
        // 重复穿戴同一装备时不重置绑定
        if (equipmentSet.getEquipment(equipment.getSlot()) == equipment) {
            return null;
        }
        Equipment replaced = equipmentSet.equip(equipment);
        // 穿上装备重新计算属性
        adaptBonus(equipmentSet.getBonusStats());
        // 替换掉的解绑
        if (replaced != null) {
            replaced.unbindDeck();
            addToInventory(replaced);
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
        adaptBonus(equipmentSet.getBonusStats());
        // 解绑卡组
        if(unequiped != null) {
            unequiped.unbindDeck();
            addToInventory(unequiped);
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