package combat;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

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
    public CombatResult battle(Entity actor, List<Entity> targets, Action action) {
        // 准备收集行动结果
        List<EffectResult> effectResults = new ArrayList<>();
        List<EntitySnapshot> targeSnapshots = new ArrayList<>();
        // 战斗前获取快照
        List<EntitySnapshot> beforeBattle = new ArrayList<>();

        EntitySnapshot actorBefore = actor.takeSnapshot();
        beforeBattle.add(actorBefore);

        
        ActionEffectInfo effectInfo = action.actionEffect();
        // 对可选目标展开行动
        for(Entity target : targets) {
            EntitySnapshot targetBefore = target.takeSnapshot();

            beforeBattle.add(targetBefore);
            // actor 行动
            Map<Effect, Integer> effects = action.execute(actorBefore, targetBefore);
            effects.forEach((effect, amount) -> {
                // 仅对范围内目标施加效果
                for(int i = 0; i < Math.min(effect.range(), targets.size()); i++) {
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
                            int calculatedAmount = recipient.takeDamage(amount);
                            effectResults.add(new EffectResult(calculatedAmount, effect.type(), recipient.takeSnapshot()));
                        }
                        case HEALING -> {
                            int calculatedAmount = recipient.heal(amount);
                            effectResults.add(new EffectResult(calculatedAmount, effect.type(), recipient.takeSnapshot()));
                        }
                    }
                }
            });

            // for(Effect effect : effectInfo.getEffects()) {
            //     //for(int i = 0; i < Math.min(effect.range(), targets.size()); i++) {
            //         // 外部调用enum的 switch(status) case
            //         // 判断效果目标
            //         Entity recipient = switch (effect.recipient()) {
            //             case ACTOR -> actor;
            //             case TARGET -> target;
            //         };
            //         // 对目标施加效果
            //         /**
            //          * entity在这里真正被修改
            //          */
            //         switch (effect.type()) {
            //             case DAMAGE -> {
            //                 int calculatedAmount = recipient.takeDamage(effect.amount());
            //                 effectResults.add(new EffectResult(calculatedAmount, effect.type(), recipient.takeSnapshot()));
            //             }
            //             case HEALING -> {
            //                 int calculatedAmount = recipient.heal(effect.amount());
            //                 effectResults.add(new EffectResult(calculatedAmount, effect.type(), recipient.takeSnapshot()));
            //             }
            //         }
            //     //}
            // }
            targeSnapshots.add(target.takeSnapshot());
        }
        return new CombatResult(
            action.name(),
            actor.takeSnapshot(),
            List.copyOf(targeSnapshots),
            List.copyOf(effectResults),
            List.copyOf(beforeBattle)
        );
    }

}