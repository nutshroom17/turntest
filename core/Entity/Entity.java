package entity;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import action.Action;
import behavior.Behavior;
import console.CombatOption;
import equipment.Equipment;
import equipment.Equipment.EquipmentSlot;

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

    // 获取行为
    public Behavior getBehavior() {
        return behavior;
    }
    // 选择战斗选项
    public CombatOption selectCombatOption() throws IOException {
        return this.behavior.selectCombatOption();
    }
    // 选择卡牌
    public Action selectAction() throws IOException {
        return this.behavior.selectAction(null);
    }
    // 索敌（暂时通用）
    public List<Entity> selectTargetFrom(List<Entity> entities, Action action) {
        return this.behavior.selectTargetFrom(entities, action, this.type);
    }

    // 装备
    public Equipment equip(Equipment equipment) {
        return null;
    }
    // 卸下指定部位
    public Equipment unequip(EquipmentSlot slot) {
        return null;
    }
    // 获取指定装备栏装备信息
    public Equipment getEquipment(EquipmentSlot slot) {
        return null;
    }
    // 装备栏是否为空
    public boolean isEquipped(EquipmentSlot slot) {
        return false;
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

    // 实体快照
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
