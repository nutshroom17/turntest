package entity;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import action.Action;
import action.ActionEffectInfo;
import behavior.Behavior;
import card.Deck;
import console.CombatOption;
import equipment.Equipment;
import equipment.EquipmentSet;
import equipment.Equipment.EquipmentSlot;

public class Entity implements EntityInfo {
    private final EntityStats stats;
    private final EntityPreset preset;
    private Deck deck;
    private String name;
    private String type;
    private Behavior behavior;
    private EquipmentSet equipmentSet;
    public Entity(String name, EntityPreset preset, Behavior behavior) {
        this.name = name;
        this.preset = preset;
        this.equipmentSet = new EquipmentSet();
        this.type = preset.getType();
        // 以后可以传入成长属性，装备等
        this.stats = new EntityStats(preset);
        this.behavior = behavior.setName(name);
    }

    // 委托stats
    public Map<String, Integer> takeDamage(int damage) {
        return stats.takeDamage(damage);
    }
    public Map<String, Integer> heal(int healing) {
        return stats.heal(healing);
    }
    public Map<String, Integer> shieldUp(int healing) {
        return stats.shieldUp(healing);
    }

    // 委托behavior
    public Behavior getBehavior() {
        return behavior;
    }
    public CombatOption selectCombatOption() throws IOException {
        return this.behavior.selectCombatOption();
    }
    public Action selectAction() throws IOException {
        // 每次行动重新组建手牌
        this.deck = new Deck();
        // 获得装备卡槽
        this.equipmentSet.setEquiomentCards(deck);
        // 组建临时卡组
        this.behavior.setDeck(deck);
        return this.behavior.selectAction();
    }
    public List<Entity> selectTargetFrom(List<Entity> entities, Action action) {
        return this.behavior.selectTargetFrom(entities, action, this.type);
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

    // 角色名
    @Override
    public String getName() {
        return name;
    }
    // 角色类型
    @Override
    public String getType() {
        return type;
    }
    
    @Override
    public int getHP() {
        return stats.getHP();
    }

    @Override
    public int getATK() {
        return stats.getATK();
    }

    @Override
    public int getSHD() {
        return stats.getSHD();
    }
    @Override
    public boolean isDead() {
        return stats.getHP() == 0;
    }

    public EntitySnapshot takeSnapshot() {
        EntitySnapshot snapshot = new EntitySnapshot(
            this.name,
            this.type,
            this.stats.getHP(),
            this.stats.getATK(),
            this.stats.getSHD(),
            this.preset.getSpawn()
        );
        return snapshot;
    }
}
