package action;


import java.util.HashMap;
import java.util.Map;

import action.ActionEffect.EffectType;
import action.ActionEffect.Recipient;
import entity.Entity;
import entity.EntityInfo;

public class Actions {

    private static final Map<String, Action> ACTION_TEMPLATE = new HashMap<>();

    public Actions() {}

    public static final Action COMMON_ATTACK = register (
        "common_attack",
        "common attack",
        (a, t) -> 
        new ActionEffect()
        .setEffect(
            Math.max(a.getATK() - t.getDEF(), 1),
            ActionEffect.EffectType.DAMAGE,
            ActionEffect.Recipient.TARGET
        )
    );

    public static final Action HEAVY_ATTACK = register(
        "heavy_attack",
        "heavy attack",
        (a, t) ->
        new ActionEffect()
        .setEffect(Math.max(a.getATK() * 2 - t.getDEF(), 1),
            ActionEffect.EffectType.DAMAGE,
            ActionEffect.Recipient.TARGET
        )
    );

    public static final Action HEALING = register(
        "healing",
        "healing",
        (a, t) ->
        new ActionEffect()
        .setEffect(a.getATK() * 1,
            ActionEffect.EffectType.HEALING,
            ActionEffect.Recipient.ACTOR
        )
    );

    public static final Action GOD_BLESSING = register(
        "god_blessing",
        "god blessing",
        (a, t) ->
        new ActionEffect()
        .setEffect(a.getATK() / 2,
            ActionEffect.EffectType.HEALING,
            ActionEffect.Recipient.ACTOR
        )
        .setEffect(Math.max(a.getATK() / 2 - t.getDEF(), 1),
            EffectType.DAMAGE,
            Recipient.TARGET
        )

    );

    private static Action register(String id, String name,  Action execute) {
        if(ACTION_TEMPLATE.containsKey(id)) {
            throw new IllegalArgumentException("Duplicate action: " + id);
        }
        // 注册Action信息
        Action action = new Action() {
            @Override
            public ActionEffectInfo execute(EntityInfo a, EntityInfo t) {
                return execute.execute(a, t);
            }
            @Override
            public String getId() {
                return id;
            }
            @Override
            public String getName() {
                return name;
            }
        };
        // 加入注册表
        ACTION_TEMPLATE.put(id, action);
        return action;
    } 

    public static Action getById(String id) {
        return ACTION_TEMPLATE.get(id);
    }
}