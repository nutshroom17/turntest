package entity.sofia;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import asset.card.CardZone;
import asset.card.Deck;
import asset.card.DeckOld;
import asset.card.DeckRule;
import asset.card.Decks;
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
    // private DeckOld deck;
    private final Deck deck = new Deck();;
    // 暂时没有区分战斗状态与非战斗状态
    private Inventory inventory;
    public Sofia(String name, EntityPreset preset, Behavior behavior) {
        super(name, preset, behavior);
        this.equipmentSet = new EquipmentSet();
        this.deck.initialize(Decks.STANTARD);
        this.inventory = new Inventory();
        // 初始化装备卡槽加入卡组
        this.deck.execute(
            DeckRule.ADD_TO_DRAW_PILE(this.equipmentSet.getEquipmentCards())
            .andThen(DeckRule.RESHUFFLE)
        );
    }

    @Override
    public ActionDefinition selectAction() throws IOException {
        getBehavior().setSTA(takeSnapshot().STA());
        ActionDefinition selected = getBehavior().selectAction(deck.preview(CardZone.HAND));
        if(selected != null) {
            costSTA(selected.cost());
        }
        return selected;
    }

    // 委托背包
    public int addToInventory(InventoryEntry item) {
        return inventory.add(item);
    }
    public void addItem(ItemDefinition item, int quantity) {
        inventory.add(item, quantity);
    }
    public void addItemById(String id, int quantity) {
        addItem(Items.getById(id), quantity);
    }
    // 自动扣除时使用？
    public void removeItem(ItemDefinition item, int quantity) {
       inventory.remove(item, quantity);
    }

    // 委托卡组
    public void addCard(ActionDefinition card) {
        this.deck.execute(DeckRule.ADD_TO_DRAW_PILE(card));
    }
    // public void removeCard(ActionDefinition card) {
    //     this.deck.removeCard(card);
    // }
    public void draw() {
        int drawable = getDrawable();
        this.deck.execute(DeckRule.DRAW(drawable));
    }

    @Override
    public void recover() {
        super.recover();
        this.deck.initialize(Decks.STANTARD);
        this.deck.execute(
            DeckRule.ADD_TO_DRAW_PILE(this.equipmentSet.getEquipmentCards())
            .andThen(DeckRule.RESHUFFLE)
        );
        this.deck.execute(DeckRule.DRAW(3));
    }

    public InventoryEntry selectItem() throws IOException {
        InventoryEntry enrty = super.getBehavior().selectItem(inventory);
        inventory.removeOne(enrty);
        return enrty;
    }

    // 委托equipmentSet
    public boolean equip(Equipment equipment) {
        Equipment replaced = equipmentSet.getEquipment(equipment.getSlot());
        if (replaced == equipment) {
            return false;
        }
        if (replaced != null) {
            // 背包无法容纳旧装备
            if (addToInventory(replaced) == 0) {
                return false;
            }
        }
        equipmentSet.equip(equipment);
        // 穿上装备重新计算属性
        adaptBonus(equipmentSet.getBonusStats());
        // 测试用log
        System.out.println(equipment.getName());
        System.out.println(equipmentSet.getBonusStats());
        return true;
    }

    public boolean unequip(EquipmentSlot slot) {
        Equipment equipment = equipmentSet.getEquipment(slot);
        // 解绑卡组
        if(equipment == null) {
            return false;
        }
        if (addToInventory(equipment) == 0) {
            return false;
        }
        equipmentSet.unequip(slot);
        // 卸下装备重新计算属性
        adaptBonus(equipmentSet.getBonusStats());
        return true;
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