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

public class CombatSystem {
    private int turn = 1;

    // 内部record 实际效果
    public record EffectResult(
        int amount,
        EffectType type,
        EntitySnapshot recipient
    ) {}

    // 内部record 储存结果
    public record CombatResult(
        String actionName,
        EntitySnapshot actor,
        EntitySnapshot target,
        List<EffectResult> effectResults,
        List<EntitySnapshot> beforeAction) {}

    // 控制台操作接口
    public CombatResult actByInput(Entity actor, Entity target, CombatOption combatPhase, Action action) {
        switch (combatPhase) {
            case BATTLE -> {
                return battle(actor, target, action);
            }
            case ITEM -> {
                System.out.println("developing");
            }
        }
        return null;
    }

    // 获取战斗前快照
    public List<EntitySnapshot> beforeBattle(Entity actor, Entity target) {
        List<EntitySnapshot> list = new ArrayList<>();
        list.add(actor.takeSnapshot());
        list.add(target.takeSnapshot());
        return list;
    }

    // 行动：Battle
    public CombatResult battle(Entity actor, Entity target, Action action) {
        // 准备收集行动结果
        List<EffectResult> effectResults = new ArrayList<>();
        // 战斗前获取快照
        List<EntitySnapshot> beforeBattle = beforeBattle(actor, target);
        EntitySnapshot actorBefore = actor.takeSnapshot();
        EntitySnapshot targetBefore = target.takeSnapshot();

        // actor 行动
        /**
         * entity在这里真正被修改
         */
        ActionEffectInfo effectInfo = action.execute(actorBefore, targetBefore);
        
        for(Effect effect : effectInfo.getEffects()) {
            // 外部调用enum的 switch(status) case
            // 判断效果目标
            Entity recipient = switch (effect.recipient()) {
                case ACTOR -> actor;
                case TARGET -> target;
            };
            // 对目标施加效果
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
        turn++;
        return new CombatResult(
            action.name(),
            actor.takeSnapshot(),
            target.takeSnapshot(),
            List.copyOf(effectResults),
            List.copyOf(beforeBattle)
        );
    }

}