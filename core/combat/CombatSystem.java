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

public class CombatSystem {
    private int turn = 1;

    // 内部record 实际效果
    public record EffectResult(
        int amount,
        EffectType type,
        Entity recipient
    ) {}

    // 内部record 储存结果
    public record CombatResult(
        String actionName,
        EntityInfo actor,
        EntityInfo target,
        List<EffectResult> effectResults) {}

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

    public CombatResult battle(Entity actor, Entity target, Action action) {
        // 准备收集行动结果
        List<EffectResult> effectResults = new ArrayList<>();
        /**
         * [控制台] 最后留下一点打出来好看。。。
         * 12/20: 也许这里取一张快照比较好。不过不用控制台的话应该也没必要。。。暂时为了debug方便而保留
         */
        System.out.println("========================");
        System.out.println(actor.getName() + " current HP: " + actor.getHP());
        System.out.println(target.getName() + " current HP: " + target.getHP());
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
                    int actualAmoumt = recipient.takeDamage(effect.amount());
                    effectResults.add(new EffectResult(actualAmoumt, effect.type(), recipient));
                }
                case HEALING -> {
                    int actualAmoumt = recipient.heal(effect.amount());
                    effectResults.add(new EffectResult(actualAmoumt, effect.type(), recipient));
                }
            }
            
        }
        turn++;
        return new CombatResult(action.getName(), actor, target, effectResults);
    }

}