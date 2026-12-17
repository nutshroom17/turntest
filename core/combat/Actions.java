package combat;


import java.util.HashMap;
import java.util.Map;

import combat.ActionEffect.EffectType;
import combat.ActionEffect.Recipient;

public class Actions {

    private static final Map<String, EntityAction> ACTION_TEMPLATE = new HashMap<>();

    public Actions() {}

    public static final EntityAction COMMON_ATTACK = register (
        "common_attack",
        (a, t) -> 
        new ActionEffect(
            "common_attack",
            "common attack"
        )
        .setEffect(
            Math.max(a.getATK() - t.getDEF(), 1),
            ActionEffect.EffectType.DAMAGE,
            ActionEffect.Recipient.TARGET
        )
    );

    public static final EntityAction HEAVY_ATTACK = register(
        "heavy_attack",
        (a, t) ->
        new ActionEffect(
            "heavy_attack",
            "heavy attack"
        )
        .setEffect(Math.max(a.getATK() * 2 - t.getDEF(), 1),
            ActionEffect.EffectType.DAMAGE,
            ActionEffect.Recipient.TARGET
        )
    );

    public static final EntityAction HEALING = register(
        "healing",
        (a, t) ->
        new ActionEffect(
            "healing",
            "healing"
        )
        .setEffect(a.getATK() * 1,
            ActionEffect.EffectType.HEALING,
            ActionEffect.Recipient.ACTOR
        )
    );

    public static final EntityAction GOD_BLESSING = register(
        "god_blessing",
        (a, t) ->
        new ActionEffect(
            "god_blessing",
            "god blessing"
        )
        .setEffect(a.getATK() / 2,
            ActionEffect.EffectType.HEALING,
            ActionEffect.Recipient.ACTOR
        )
        .setEffect(Math.max(a.getATK() / 2 - t.getDEF(), 1),
            EffectType.DAMAGE,
            Recipient.TARGET
        )

    );

    private static EntityAction register(String id, EntityAction action) {
        if(ACTION_TEMPLATE.containsKey(id)) {
            throw new IllegalArgumentException("Duplicate action: " + id);
        }
        ACTION_TEMPLATE.put(id, action);
        return action;
    } 
}