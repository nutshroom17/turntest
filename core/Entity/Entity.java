package entity;

import action.Action;
import action.ActionEffectInfo;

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

    public ActionEffectInfo execute(Entity target, Action action) {
        return action.execute(this, target);
    }
    public int takeDamage(int damage) {
        return stats.takeDamage(damage);
    }
    public int heal(int healing) {
        return stats.heal(healing);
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
    @Override
    public boolean isDead() {
        return stats.getHP() == 0;
    }

    @Override
    public EntitySnapshot takeSnapshot() {
        EntitySnapshot snapshot = new EntitySnapshot(
            this.name,
            this.type,
            this.stats.getHP(),
            this.stats.getATK(),
            this.stats.getDEF()
        );
        return snapshot;
    }
}
