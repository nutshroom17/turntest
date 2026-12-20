package combat;

import java.util.ArrayList;
import java.util.List;

import action.Action;
import action.ActionEffect.EffectType;
import action.Effect;
import console.ActionOption;
import console.CombatOption;
import action.ActionEffectInfo;
import action.Actions;
import entity.Entity;
import entity.EntityInfo;
import entity.EntitySnapshot;
import combat.Result.CombatResult;
import combat.Result.EffectResult;

public class Battle {

    // 行动：Battle
    public CombatResult battle(Entity actor, Entity target, Action action) {
        // 准备收集行动结果
        List<EffectResult> effectResults = new ArrayList<>();
        // 战斗前获取快照
        List<EntitySnapshot> beforeBattle = new ArrayList<>();

        EntitySnapshot actorBefore = actor.takeSnapshot();
        EntitySnapshot targetBefore = target.takeSnapshot();

        beforeBattle.add(actorBefore);
        beforeBattle.add(targetBefore);

        // actor 行动
        ActionEffectInfo effectInfo = action.execute(actorBefore, targetBefore);
        
        for(Effect effect : effectInfo.getEffects()) {
            // 外部调用enum的 switch(status) case
            // 判断效果目标
            Entity recipient = switch (effect.recipient()) {
                case ACTOR -> actor;
                case TARGET -> target;
            };
            // 对目标施加效果
            /**
             * entity在这里真正被修改
             */
            switch (effect.type()) {
                case DAMAGE -> {
                    int calculatedAmount = recipient.takeDamage(effect.amount());
                    effectResults.add(new EffectResult(calculatedAmount, effect.type(), recipient.takeSnapshot()));
                }
                case HEALING -> {
                    int calculatedAmount = recipient.heal(effect.amount());
                    effectResults.add(new EffectResult(calculatedAmount, effect.type(), recipient.takeSnapshot()));
                }
            }
            
        }
        return new CombatResult(
            action.name(),
            actor.takeSnapshot(),
            target.takeSnapshot(),
            List.copyOf(effectResults),
            List.copyOf(beforeBattle)
        );
    }

}