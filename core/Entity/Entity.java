package entity;

import combat.EffectInfo;
import combat.EntityAction;

public class Entity implements EntityInfo {
    private final EntityStats stats;
    private String name;
    private String type;
    public Entity(String name, EntityPreset preset) {
        this.name = name;
        this.type = preset.getType();
        // 以后可以传入成长属性，装备等
        this.stats = new EntityStats(preset);
    }

    public EffectInfo execute(Entity target, EntityAction action) {
        return action.execute(this, target);
    }
    public void takeDamage(int damage) {
        stats.takeDamage(damage);
    }
    public void heal(int healing) {
        stats.heal(healing);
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
    public int getDEF() {
        return stats.getDEF();
    }

}
