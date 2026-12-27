package entity;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import asset.definition.ActionDefinition;
import asset.definition.Item;
import asset.equipment.Equipment;
import asset.equipment.EquipmentSet;
import asset.equipment.Equipment.EquipmentSlot;
import asset.inventory.Inventory;
import asset.inventory.InventoryEntry;
import console.CombatOption;
import entity.data.EntityInfo;
import entity.data.EntityPreset;
import entity.data.EntitySnapshot;
import entity.data.EntityStats;
import entity.sofia.BonusStats;

public abstract class Entity implements EntityInfo {
    private final EntityStats stats;
    private final EntityPreset preset;
    private String name;
    private String type;
    private Behavior behavior;
    public Entity(String name, EntityPreset preset, Behavior behavior) {
        this.name = name;
        this.preset = preset;
        this.type = preset.getType();
        this.stats = new EntityStats(preset);
        this.behavior = behavior.setName(name);
    }

    // 受到伤害
    public Map<String, Integer> takeDamage(int damage) {
        return stats.takeDamage(damage);
    }
    // 获得治疗
    public Map<String, Integer> heal(int healing) {
        return stats.heal(healing);
    }
    // 获得护盾
    public Map<String, Integer> shieldUp(int healing) {
        return stats.shieldUp(healing);
    }
    // 刷新状态
    public void recover() {
        this.stats.recover();
    }

    // 精力扣除
    public void costSTA(int cost) {
        this.stats.costSTA(cost);
    }

    // 获取行为
    public Behavior getBehavior() {
        return behavior;
    }
    // 选择战斗选项
    public CombatOption selectCombatOption() throws IOException {
        return this.behavior.selectCombatOption();
    }
    // 选择卡牌
    public ActionDefinition selectAction() throws IOException {
        return this.behavior.selectAction(null);
    }
    public InventoryEntry selectItem() throws IOException {
        return this.behavior.selectItem(null);
    }
    // 索敌（暂时通用）
    public List<Entity> selectTargetFrom(List<Entity> entities) {
        return this.behavior.selectTargetFrom(entities, this.type);
    }

    protected void adaptBonus(BonusStats bonusStats) {
        // BonusStats.EMPTY
        this.stats.adaptBonus(bonusStats);
    }
    
    public int getDrawable() {
        return this.stats.getDrawable();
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
    public int getMaxHP() {
        return stats.getMaxHP();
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

    // 实体快照
    public EntitySnapshot takeSnapshot() {
        EntitySnapshot snapshot = new EntitySnapshot(
            this.name,
            this.type,
            this.stats.getHP(),
            this.stats.getATK(),
            this.stats.getSHD(),
            this.preset.getSpawn(),
            this.stats.getMaxHP(),
            this.stats.getSTA()
        );
        return snapshot;
    }
}
