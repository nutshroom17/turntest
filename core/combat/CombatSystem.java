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
    public List<EntitySnapshot> beforeBattle(EntityInfo actor, EntityInfo target) {
        List<EntitySnapshot> list = new ArrayList<>();
        list.add(actor.takeSnapshot());
        list.add(target.takeSnapshot());
        return list;
    }

    // 行动：Battle
    public CombatResult battle(Entity actor, Entity target, Action action) {
        // 准备收集行动结果
        List<EffectResult> effectResults = new ArrayList<>();
        List<EntitySnapshot> beforeBattle = beforeBattle(actor, target);
        /**
         * [控制台] 最后留下一点打出来好看。。。
         * 12/20: 也许这里取一张快照比较好。不过不用控制台的话应该也没必要。。。暂时为了debug方便而保留
         */
        // System.out.println("========================");
        // System.out.println(actor.getName() + " current HP: " + actor.getHP());
        // System.out.println(target.getName() + " current HP: " + target.getHP());
        /**
         * [控制台]
         */

        // actor 行动
        ActionEffectInfo effectInfo = actor.execute(target, action);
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
            effectResults,
            beforeBattle
        );
    }

}