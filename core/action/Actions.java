package action;


import java.util.HashMap;
import java.util.Map;

import action.ActionEffect.EffectType;
import action.ActionEffect.Recipient;
import entity.Entity;
import entity.data.EntityInfo;

// 沿用物品注册表的设计
public class Actions {

    private static final Map<String, Action> ACTION_TEMPLATE = new HashMap<>();

    public Actions() {}

    public static final Action EMPTY = register (
        "empty",
        "do nothing",
        0,
        new ActionEffect()
    );

    public static final Action COMMON_ATTACK = register (
        "common_attack",
        "common attack",
        1,
        new ActionEffect()
        .addEffect(
            (a, r) -> a.ATK() + 3,
            1,
            1,
            EffectType.DAMAGE,
            Recipient.TARGET
        )
    );

    public static final Action HEAVY_ATTACK = register(
        "heavy_attack",
        "heavy attack",
        2,
        new ActionEffect()
        .addEffect(
            (a, r) -> a.ATK() + 5,
            1,
            1,
            EffectType.DAMAGE,
            Recipient.TARGET
        )
    );
    public static final Action SWEEP = register(
        "sweep",
        "sweep",
        2,
        new ActionEffect()
        .addEffect(
            (a, r) -> a.ATK() + 2,
            3,
            1,
            EffectType.DAMAGE,
            Recipient.TARGET
        )
    );

    public static final Action HEALING = register(
        "healing",
        "healing",
        1,
        new ActionEffect()
        .addEffect(
            (a, r) -> a.ATK() + 3,
            1,
            1,
            EffectType.HEALING,
            Recipient.ACTOR
        )
    );

    public static final Action GOD_BLESSING = register(
        "god_blessing",
        "god blessing",
        2,
        new ActionEffect()
        .addEffect(
            (a, r) -> Math.min(a.ATK() + 1, 3),
            3,
            2,
            EffectType.DAMAGE,
            Recipient.TARGET
        )
        .addEffect(
            (a, r) -> a.ATK() + 2,
            1,
            1,
            EffectType.HEALING,
            Recipient.ACTOR
        )
    );

    public static final Action GAIN_SHIELD = register(
        "gain_shield",
        "gain shield",
        1,
        new ActionEffect()
        .addEffect(
            (a, r) -> 3,
            1,
            1,
            EffectType.SHIELD_UP,
            Recipient.ACTOR
        )
    );

    public static final Action SHIELD_ATTACK = register(
        "shield_attack",
        "shield attack",
        1,
        new ActionEffect()
        .addEffect(
            (a, r) -> a.ATK() + 2,
            1,
            1,
            EffectType.DAMAGE,
            Recipient.TARGET
        )
        .addEffect(
            (a, r) -> 1,
            1,
            1,
            EffectType.SHIELD_UP,
            Recipient.ACTOR
        )
    );

    public static final Action SHIELD_IMPACT = register(
        "shield_impact",
        "shield impact",
        2,
        new ActionEffect()
        .addEffect(
            (a, r) -> a.SHD(),
            1,
            1,
            EffectType.DAMAGE,
            Recipient.TARGET
        )
    );

    public static final Action GOD_PUNISHMENT = register(
        "god_punishment",
        "god's punishment",
        0,
        new ActionEffect()
        .addEffect(
            (a, r) -> 99,
            99,
            3,
            EffectType.DAMAGE,
            Recipient.TARGET
        )
        .addEffect(
            (a, r) -> 99,
            99,
            1,
            EffectType.DAMAGE,
            Recipient.ACTOR
        )
    );

    public static final Action RAILGUN = register(
            "railgun",
            "railgun",
            99,
            new ActionEffect()
            .addEffect((e, r) -> 32767, 1, 1, EffectType.DAMAGE, Recipient.TARGET)
        );

    // 当实现一个接口需要大量没有实际意义的默认方法时，可以重新考虑接口的职责是否过多
    private static Action register(String id, String name, int level,  ActionEffect effect) {
        if(ACTION_TEMPLATE.containsKey(id)) {
            throw new IllegalArgumentException("Duplicate action: " + id);
        }
        Action action = new Action(id, name, level, effect);
        // 加入注册表
        ACTION_TEMPLATE.put(id, action);
        return action;
    }

    public static Action getById(String id) {
        if(id == null || id.equals("")) {
            throw new IllegalArgumentException("Invalid id: Actions.getById;");
        }
        Action action = ACTION_TEMPLATE.get(id);
        if(action == null) {
            throw new IllegalArgumentException("Unregistered action.");
        }
        return action;
    }
}