package Entity;

import Controller.AttackResolt;

public class Entity {
    private Entitiestats stats;
    private String name;
    private String type;
    public Entity(String name, EntityPreset preset) {
        this.name = name;
        this.type = preset.getType();
        this.stats = new Entitiestats(preset);
    }

    public AttackResolt attack(Entity target) {
        // 计算伤害
        int damage = Math.max(this.stats.getATK() - target.getStats().getDEF(), 1);
        return new AttackResolt(damage);
    }

    // 角色名
    public String getName() {
        return name;
    }

    // 角色类型
    public String getType() {
        return type;
    }

    // 角色实时状态
    public Entitiestats getStats() {
        return this.stats;
    }
}
