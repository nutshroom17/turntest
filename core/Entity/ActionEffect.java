package entity;

public class ActionEffect implements EffectInfo {
    private String id;
    private String name;
    // type 预期与控制台输出（即渲染）有关
    private String type;
    private int damage;
    private int healing;
    public ActionEffect(String id, String name, String type) {
        this.id = id;
        this.name = name;
        this.type = type;
    }
    public ActionEffect setDamage(int damage) {
        this.damage = damage;
        return this;
    }
    public ActionEffect setHealing(int healing) {
        this.healing = healing;
        return this;
    }
    @Override
    public int getDamage() {
        return this.damage;
    }
    @Override
    public int getHealing() {
        return healing;
    }
    @Override
    public String getId() {
        return id;
    }
    @Override
    public String getName() {
        return name;
    }
    @Override
    public String getType() {
        return type;
    }
}

