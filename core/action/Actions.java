package action;


import java.util.HashMap;
import java.util.Map;

import action.ActionEffect.EffectType;
import action.ActionEffect.Recipient;
import entity.Entity;
import entity.EntityInfo;

// 沿用物品注册表的设计
public class Actions {

    private static final Map<String, Action> ACTION_TEMPLATE = new HashMap<>();

    public Actions() {}

    public static final Action COMMON_ATTACK = register (
        "common_attack",
        "common attack",
        (a, t) -> 
        new ActionEffect()
        .addEffect(
            Math.max(a.ATK() - t.DEF(), 1),
            1,
            EffectType.DAMAGE,
            Recipient.TARGET
        )
    );

    public static final Action HEAVY_ATTACK = register(
        "heavy_attack",
        "heavy attack",
        (a, t) ->
        new ActionEffect()
        .addEffect(Math.max(a.ATK() * 2 - t.DEF(), 1),
            1,
            EffectType.DAMAGE,
            Recipient.TARGET
        )
    );

    public static final Action HEALING = register(
        "healing",
        "healing",
        (a, t) ->
        new ActionEffect()
        .addEffect(a.ATK() * 1,
            1,
            EffectType.HEALING,
            Recipient.ACTOR
        )
    );

    public static final Action GOD_BLESSING = register(
        "god_blessing",
        "god blessing",
        (a, t) ->
        new ActionEffect()
        .addEffect(a.ATK() / 2,
            99,
            EffectType.HEALING,
            Recipient.ACTOR
        )
        .addEffect(Math.max(a.ATK() / 2 - t.DEF(), 1),
            1,
            EffectType.DAMAGE,
            Recipient.TARGET
        )

    );

    // 当实现一个接口需要大量没有实际意义的默认方法时，可以重新考虑接口的职责是否过多
    private static Action register(String id, String name,  ActionExecutor executor) {
        if(ACTION_TEMPLATE.containsKey(id)) {
            throw new IllegalArgumentException("Duplicate action: " + id);
        }
        Action action = new Action(id, name, executor);
        // 加入注册表
        ACTION_TEMPLATE.put(id, action);
        return action;
    } 

    public static Action getById(String id) {
        return ACTION_TEMPLATE.get(id);
    }
}