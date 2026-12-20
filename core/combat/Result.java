package combat;

import java.util.List;

import action.ActionEffect.EffectType;
import entity.EntitySnapshot;

public class Result {

    public record EffectResult(
        int amount,
        EffectType type,
        EntitySnapshot recipient
    ) {}

    public record CombatResult(
        String actionName,
        EntitySnapshot actor,
        List<EntitySnapshot> targets,
        List<EffectResult> effectResults,
        List<EntitySnapshot> beforeAction
    ) {}
}