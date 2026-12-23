package combat;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

import asset.definition.ActionDefinition;
import asset.definition.EquipmentDefinition;
import asset.definition.Item;
import asset.definition.ItemDefinition;
import asset.equipment.Equipment;
import asset.inventory.InventoryEnrty;
import asset.item.ItemStack;
import entity.Entity;
import entity.sofia.Sofia;
import combat.Result.*;
import console.CombatOption;
import effect.Effect;
import effect.EffectDefinition;
import effect.EffectInfo;

public class CombatSystem {
    private List<Entity> entities;
    private int currentIndex = 0;
    private int round = 1;
    private Battle battle;
    private UseItem useItem;
    private boolean win = false;
    private boolean defeat = false;

    public CombatSystem(List<Entity> entities) {
        this.battle = new Battle();
        this.useItem = new UseItem();
        this.entities = entities;
        // 排除死亡个体
        this.entities = this.getActiveList();
        // 开局判断是否胜利
        updateOutcome();
    }

    public boolean isWin() {
        return win;
    }
    public boolean isDefeat() {
        return defeat;
    }

    // 每次判断游戏是否结束
    private void updateOutcome() {
        boolean playerAlive = false;
        boolean enemyAlive = false;
        for (Entity entity : entities) {
            if (entity.isDead()) {
                continue;
            }
            if ("player".equals(entity.getType())) {
                playerAlive = true;
            }
            if ("enemy".equals(entity.getType())) {
                enemyAlive = true;
            }
        }
        defeat = !playerAlive;
        win = playerAlive && !enemyAlive;
    }

    // 取出未死亡实体
    private List<Entity> getActiveList() {
        List<Entity> newList = new ArrayList<>(); 
        for(Entity e : entities) {
            if(!e.isDead()) {
                newList.add(e);
            }
        }
        return newList;
    }

    // 实时行动对象
    private Entity getCurrentActor() {
        // 根据行动顺序下标取得行动者
        return entities.get(currentIndex);
    }

    // 回合内推进（代替for循环）为下一轮取actor准备
    private void advanceTurn() {
        do {
            // 行动顺序下标推进一位
            currentIndex++;
            // 若回合完成，下标刷新并进行下回合
            if (currentIndex >= entities.size()) {
                currentIndex = 0;
                round++;
            }
        // 若下一个行动者死亡，则行动顺序下标再+1，跳过下一个行动者
        } while (entities.get(currentIndex).isDead());
    }

    /**
     * 1>通过下标逐个取得actor
     * 2>每次只取得一个结果
     */
    public CombatResult act() throws IOException {
        updateOutcome();
        // 每次战斗获得还活着的实体
        List<Entity> activeList = getActiveList();
        // 胜利或战败时无法combat
        if (win || defeat) {
            throw new IllegalStateException("Combat finished.");
        }
        CombatResult result;
        // 根据下标取得行动者
        Entity actor = getCurrentActor();
        // actor选择行动类型
        CombatOption combatOption = actor.selectCombatOption();
        List<Entity> targets = actor.selectTargetFrom(activeList);

        switch (combatOption) {
            case BATTLE -> {
                // actor选择行动选项
                ActionDefinition action = actor.selectAction();
                // 根据activeList和action取得目标（通过action范围取得之机能未实现）

                result = battle(actor, targets, action);
            }
            case ITEM -> {
                InventoryEnrty entry = actor.selectItem();
                result = useItem(actor, targets, entry);
            }
            default -> throw new IllegalArgumentException("Invalid combat option: " + combatOption.name());
        }
        updateOutcome();
        if (!win && !defeat && result != null) {
            advanceTurn();
        }
        return result;
    }

    public CombatResult battle(Entity actor, List<Entity> targets, ActionDefinition action) {
        return this.battle.battle(actor, targets, action);
    }

    public CombatResult useItem(Entity actor, List<Entity> targets, InventoryEnrty entry) {
        if(entry instanceof ItemStack itemStack) {
            return this.useItem.use(actor, targets, itemStack.getItem());
        }
        // 装备类待修正
        if(entry instanceof Equipment equipment) {
            if(actor instanceof Sofia sofia) {
                sofia.equip(equipment);
                System.out.println(equipment.getName());
                return new CombatResult(
                    equipment.getName(),
                    actor.takeSnapshot(),
                    List.of(),
                    List.of(),
                    List.of()
        );
            }
        }
        throw new IllegalStateException("Invalid item.");
    }

    public int getRound() {
        return round;
    }
}