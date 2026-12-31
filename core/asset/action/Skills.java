package asset.action;


import java.util.HashMap;
import java.util.Map;

import asset.definition.SkillDefinition;
import effect.Effect;
import effect.EffectType;
import effect.Effect.Recipient;
import entity.Entity;
import entity.data.EntityInfo;

// 沿用物品注册表的设计
public class Skills {

    private static final Map<String, SkillDefinition> ACTION_TEMPLATE = new HashMap<>();

    public Skills() {}

    public static final SkillDefinition EMPTY = register (
        "empty",
        "do nothing",
        0,
        0,
        new Effect()
    );

    public static final SkillDefinition COMMON_ATTACK = register (
        "common_attack",
        "common attack",
        1,
        1,
        new Effect()
        .addEffect(
            (a, r) -> a.ATK() + 3,
            1,
            1,
            EffectType.DAMAGE,
            Recipient.TARGET
        )
    );

    public static final SkillDefinition HEAVY_ATTACK = register(
        "heavy_attack",
        "heavy attack",
        2,
        1,
        new Effect()
        .addEffect(
            (a, r) -> a.ATK() + 5,
            1,
            1,
            EffectType.DAMAGE,
            Recipient.TARGET
        )
    );
    public static final SkillDefinition SWEEP = register(
        "sweep",
        "sweep",
        2,
        1,
        new Effect()
        .addEffect(
            (a, r) -> a.ATK() + 2,
            3,
            1,
            EffectType.DAMAGE,
            Recipient.TARGET
        )
    );

    public static final SkillDefinition HEALING = register(
        "healing",
        "healing",
        1,
        1,
        new Effect()
        .addEffect(
            (a, r) -> a.ATK() + 3,
            1,
            1,
            EffectType.HEALING,
            Recipient.ACTOR
        )
    );

    public static final SkillDefinition GOD_BLESSING = register(
        "god_blessing",
        "god blessing",
        2,
        1,
        new Effect()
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

    public static final SkillDefinition GAIN_SHIELD = register(
        "gain_shield",
        "gain shield",
        1,
        1,
        new Effect()
        .addEffect(
            (a, r) -> 3,
            1,
            1,
            EffectType.GAIN_SHD,
            Recipient.ACTOR
        )
    );

    public static final SkillDefinition SHIELD_ATTACK = register(
        "shield_attack",
        "shield attack",
        1,
        1,
        new Effect()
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
            EffectType.GAIN_SHD,
            Recipient.ACTOR
        )
    );

    public static final SkillDefinition SHIELD_IMPACT = register(
        "shield_impact",
        "shield impact",
        2,
        1,
        new Effect()
        .addEffect(
            (a, r) -> a.SHD(),
            1,
            1,
            EffectType.DAMAGE,
            Recipient.TARGET
        )
    );

    public static final SkillDefinition GOD_PUNISHMENT = register(
        "god_punishment",
        "god's punishment",
        0,
        0,
        new Effect()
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

    public static final SkillDefinition RAILGUN = register(
            "railgun",
            "railgun",
            99,
            0,
            new Effect()
            .addEffect((e, r) -> 32767, 1, 1, EffectType.DAMAGE, Recipient.TARGET)
        );

    // 当实现一个接口需要大量没有实际意义的默认方法时，可以重新考虑接口的职责是否过多
    private static SkillDefinition register(String id, String name, int level, int cost, Effect effect) {
        if(ACTION_TEMPLATE.containsKey(id)) {
            throw new IllegalArgumentException("Duplicate action: " + id);
        }
        SkillDefinition action = new SkillDefinition(id, name, level, cost, effect);
        // 加入注册表
        ACTION_TEMPLATE.put(id, action);
        return action;
    }

    public static SkillDefinition getById(String id) {
        if(id == null || id.equals("")) {
            throw new IllegalArgumentException("Invalid id: Actions.getById;");
        }
        SkillDefinition action = ACTION_TEMPLATE.get(id);
        if(action == null) {
            throw new IllegalArgumentException("Unregistered action.");
        }
        return action;
    }
}