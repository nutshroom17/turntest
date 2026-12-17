package combat;

import action.Action;
import action.Effect;
import action.ActionEffectInfo;
import action.ActionPhase;
import action.Actions;
import entity.Entity;

public class CombatSystem {
    private int turn = 1;

    // 控制台操作接口
    public void actByInput(Entity actor, Entity target, CombatPhase combatPhase, ActionPhase actionPhase, int count) {
        Action action = switch (actionPhase) {
            case COMMON_ATTACK -> Actions.COMMON_ATTACK;
            case HEAVY_ATTACK -> Actions.HEAVY_ATTACK;
            case HEALING -> Actions.HEALING;
            case GOD_BLESSING -> Actions.GOD_BLESSING;
        };
        switch (combatPhase) {
            case BATTLE -> battle(actor, target, action, count);
            case ITEM -> System.out.println("developing");
        }
    }

    public void battle(Entity actor, Entity target, Action action, int count) {
        /**
         * [控制台]
         */
        System.out.println("========================");
        System.out.println("[turn" + count + "]");
        System.out.println("> " + actor.getName() + " active.");
        System.out.println(actor.getName() + " current HP: " + actor.getHP());
        System.out.println(target.getName() + " current HP: " + target.getHP());
        /**
         * [控制台]
         */

        // actor 行动
        ActionEffectInfo effectInfo = actor.execute(target, action);
        System.out.println(" > " + actor.getName() + " used " + effectInfo.getName() + " on " + target.getName());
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
                    recipient.takeDamage(effect.amount());
                    /**
                     * [控制台]
                     */
                    System.out.println("  > " + recipient.getName() + " take " + effect.amount() + " damage.");
                    System.out.println("   > " + recipient.getName() + " remaining HP: " + recipient.getHP());
                    /**
                     * [控制台]
                     */
                }
                case HEALING -> {
                    recipient.heal(effect.amount());
                    /**
                     * [控制台]
                     */
                    System.out.println("  > " + recipient.getName() + " get " + effect.amount() + " healing.");
                    System.out.println("   > " + recipient.getName() + " remaining HP: " + recipient.getHP());
                    /**
                     * [控制台]
                     */
                }
            }
        }
        /**
         * [控制台]
         */
        turn++;
        System.out.println("========================");
        System.out.println("");
        /**
         * [控制台]
         */
    }

}