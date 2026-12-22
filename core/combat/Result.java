package combat;

import java.util.List;
import java.util.Map;

import action.ActionEffect.EffectType;
import entity.data.EntitySnapshot;

public class Result {

    // 单次技能效果结果
    public record EffectResult(
        Map<String, Integer> amounts,
        EffectType type,
        EntitySnapshot recipient,
        boolean isKilled
    ) {}

    // 整个技能结果
    public record CombatResult(
        String actionName,
        EntitySnapshot actor,
        List<EntitySnapshot> targets,
        List<EffectResult> effectResults,
        List<EntitySnapshot> beforeAction
    ) {}
}