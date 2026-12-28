package combat;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import asset.action.Actions;
import asset.definition.ActionDefinition;
import asset.equipment.Equipment;
import asset.inventory.InventoryEntry;
import asset.item.ItemStack;
import console.ActionOption;
import console.CombatOption;
import effect.Effect;
import effect.EffectDefinition;
import effect.EffectInfo;
import effect.Effect.EffectType;
import entity.Entity;
import entity.data.EntityInfo;
import entity.data.EntitySnapshot;
import entity.sofia.Sofia;
import combat.Result.CombatResult;
import combat.Result.EffectResult;

public class CombatResolution {

    // 行动：Battle
    public CombatResult resolve(Entity actor, List<Entity> targets, EffectInfo actionEffect, String actionName) {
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
        List<EffectDefinition> effects = actionEffect.getEffects();

        for(EffectDefinition effect : effects) {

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
                for(int i = 0; i < effect.times(); i++) {
                    // 每次攻击独立计算数值
                    // 玩家属性按照技能使用前算
                    int amount = effect.calculator().calculate(actorBefore, recipient.takeSnapshot());
                    boolean wasAlive = !recipient.isDead();

                    Map<String, Integer> calculatedAmount;
                    
                    switch (effect.type()) {
                        case DAMAGE -> {
                            calculatedAmount = recipient.takeDamage(amount);
                        }
                        case HEALING -> {
                            calculatedAmount = recipient.heal(amount);
                        }
                        case SHIELD_UP -> {
                            calculatedAmount = recipient.shieldUp(amount);
                        }
                        default -> {
                            calculatedAmount = new HashMap<>();
                        }
                    }
                    // 记录每次效果的快照
                    boolean killed = wasAlive && recipient.isDead();
                    effectResults.add(new EffectResult(calculatedAmount, effect.type(), recipient.takeSnapshot(), killed));
                }
                
            }

        }
        // 获取结束时快照
        targeSnapshots = takeSnapshots(targets);
        
        return new CombatResult(
            actionName,
            actor.takeSnapshot(),
            List.copyOf(targeSnapshots),
            List.copyOf(effectResults),
            List.copyOf(beforeBattle)
        );
    }

    // // [待修改] 这里装备使用时机有问题，实际上进入回合前属性就已经点上了，后续装备效果按照的是适配装备属性后的数值
    // public CombatResult resolve(Entity actor, List<Entity> targets, InventoryEntry entry) {
    //     if(entry instanceof Equipment equipment && actor instanceof Sofia sofia) {
    //         if (!sofia.equip(equipment)) return null;
    //     }
    //     return resolve(actor, targets, entry.getEffect(), entry.getName());
    // }

    private List<EntitySnapshot> takeSnapshots(List<Entity> entities) {
        List<EntitySnapshot> snapshots = new ArrayList<>();

        for (Entity entity : entities) {
            snapshots.add(entity.takeSnapshot());
        }

        return List.copyOf(snapshots);
    }
}