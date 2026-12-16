package entity;

import combat.ActionResult;

public class Entity {
    private final EntityStats stats;
    private String name;
    private String type;
    public Entity(String name, EntityPreset preset) {
        this.name = name;
        this.type = preset.getType();
        // 以后可以传入成长属性，装备等
        this.stats = new EntityStats(preset);
    }

    public ActionResult execute(Entity target, Action action) {
        return action.excute(this, target);
    }
    public void takeDamage(int damage) {
        stats.takeDamage(damage);
    }

    // 角色名
    public String getName() {
        return name;
    }

    // 角色类型
    public String getType() {
        return type;
    }

    public int getHP() {
        return stats.getHP();
    }

    public int getATK() {
        return stats.getATK();
    }

    public int getDEF() {
        return stats.getDEF();
    }

}
