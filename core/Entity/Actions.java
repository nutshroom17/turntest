package entity;


import java.util.HashMap;
import java.util.Map;

public class Actions {

    private static final Map<String, EffectInfo> Attack_TEMPLATE = new HashMap<>();

    public Actions() {}

    public static final EntityAction COMMON_ATTACK = (a, t) -> register(
        new ActionEffect(
            "common_attack",
            "common attack",
            "attack"
        ).setDamage(Math.max(a.getATK() - t.getDEF(), 1))
    );

    public static final EntityAction HEAVY_ATTACK = (a, t) -> register(
        new ActionEffect(
            "heavy_attack",
            "heavy attack",
            "attack"
        ).setDamage(Math.max(a.getATK() * 2 - t.getDEF(), 1))
    );

    public static final EntityAction HEALING = (a, t) -> register(
        new ActionEffect(
            "healing",
            "healing",
            "heal"
        ).setHealing(a.getATK() * -1)
    );

    // public static final EntityAction GOD_BLESSING = (a, t) -> register(
    //     new ActionEffect(
    //         "god_blessing",
    //         "god blessing",
    //         "heal"
    //     ).setHealing(a.getATK() / 2)
    //     .setDamage(Math.max(a.getATK() / 2 - t.getDEF(), 1))

    // );

    private static EffectInfo register(EffectInfo effect) {
        if(Attack_TEMPLATE.containsKey(effect.getId())) {
            throw new IllegalArgumentException("Duplicate action: " + effect.getId());
        }
        return effect;
    } 
}