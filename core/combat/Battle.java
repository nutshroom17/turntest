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

        // 战斗前获取快照
        beforeBattle.addAll(takeSnapshots(targets));

        // actor 行动
        List<Effect> effects = action.actionEffect().getEffects();

        for(Effect effect : effects) {
            
            List<Entity> recipients = switch (effect.recipient()) {
                case ACTOR -> List.of(actor);
                // 从索引 0 到索敌范围内的全部目标
                case TARGET -> targets.subList(0, Math.min(effect.range(), targets.size()));
            };

            /**
             * entity在这里真正被修改
             */
            // 对范围内目标施加效果
            for (Entity recipient : recipients) {
                // 战斗前计算数值
                int amount = effect.calculator().calculate(actor.takeSnapshot(), recipient.takeSnapshot());
                for(int i = 0; i < effect.times(); i++) {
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
            }

        }
        // 获取结束时快照
        targeSnapshots = takeSnapshots(targets);
        
        return new CombatResult(
            action.name(),
            actor.takeSnapshot(),
            List.copyOf(targeSnapshots),
            List.copyOf(effectResults),
            List.copyOf(beforeBattle)
        );
    }

    private List<EntitySnapshot> takeSnapshots(List<Entity> entities) {
        List<EntitySnapshot> snapshots = new ArrayList<>();

        for (Entity entity : entities) {
            snapshots.add(entity.takeSnapshot());
        }

        return List.copyOf(snapshots);
    }
}