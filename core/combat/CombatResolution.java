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

    // 陦悟勘�ｼ咤attle
    public CombatResult resolve(Entity actor, List<Entity> targets, EffectInfo actionEffect, String actionName) {
        // 蜃�螟�謾ｶ髮�陦悟勘扈捺棡
        List<EffectResult> effectResults = new ArrayList<>();
        List<EntitySnapshot> targeSnapshots = new ArrayList<>();
        // 謌俶沫蜑崎執蜿門ｿｫ辣ｧ
        List<EntitySnapshot> beforeBattle = new ArrayList<>();

        EntitySnapshot actorBefore = actor.takeSnapshot();
        beforeBattle.add(actorBefore);

        // 謌俶沫蜑崎執蜿門ｿｫ辣ｧ
        beforeBattle.addAll(takeSnapshots(targets));

        // actor 陦悟勘
        List<EffectDefinition> effects = actionEffect.getEffects();

        for(EffectDefinition effect : effects) {

            List<Entity> recipients = switch (effect.recipient()) {
                case ACTOR -> List.of(actor);
                // 莉守ｴ｢蠑� 0 蛻ｰ邏｢謨瑚激蝗ｴ蜀�逧�蜈ｨ驛ｨ逶ｮ譬�
                case TARGET -> targets.subList(0, Math.min(effect.range(), targets.size()));
            };

            /**
             * entity蝨ｨ霑咎�檎悄豁｣陲ｫ菫ｮ謾ｹ
             */
            // 蟇ｹ闌�蝗ｴ蜀�逶ｮ譬�譁ｽ蜉�謨域棡
            for (Entity recipient : recipients) {
                for(int i = 0; i < effect.times(); i++) {
                    // 豈乗ｬ｡謾ｻ蜃ｻ迢ｬ遶玖ｮ｡邂玲焚蛟ｼ
                    // 邇ｩ螳ｶ螻樊�ｧ謖臥�ｧ謚�閭ｽ菴ｿ逕ｨ蜑咲ｮ�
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
                    // 隶ｰ蠖墓ｯ乗ｬ｡謨域棡逧�蠢ｫ辣ｧ
                    boolean killed = wasAlive && recipient.isDead();
                    effectResults.add(new EffectResult(calculatedAmount, effect.type(), recipient.takeSnapshot(), killed));
                }
                
            }

        }
        // 闔ｷ蜿也ｻ捺據譌ｶ蠢ｫ辣ｧ
        targeSnapshots = takeSnapshots(targets);
        
        return new CombatResult(
            actionName,
            actor.takeSnapshot(),
            List.copyOf(targeSnapshots),
            List.copyOf(effectResults),
            List.copyOf(beforeBattle)
        );
    }

    public CombatResult resolve(Entity actor, List<Entity> targets, InventoryEntry entry) {
        if(entry instanceof Equipment equipment && actor instanceof Sofia sofia) {
            sofia.equip(equipment);
        }
        return resolve(actor, targets, entry.getEffect(), entry.getName());
    }

    private List<EntitySnapshot> takeSnapshots(List<Entity> entities) {
        List<EntitySnapshot> snapshots = new ArrayList<>();

        for (Entity entity : entities) {
            snapshots.add(entity.takeSnapshot());
        }

        return List.copyOf(snapshots);
    }
}