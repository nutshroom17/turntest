package combat;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import action.Action;
import entity.Entity;

import combat.Result.*;
import console.CombatOption;

public class CombatSystem {
    private List<Entity> entities;
    private int currentIndex = 0;
    private int round = 1;
    private Battle battleAct;
    private boolean win = false;
    private boolean defeat = false;

    public CombatSystem(List<Entity> entities) {
        this.battleAct = new Battle();
        this.entities = entities;
    }

    public boolean isDefeat() {
        return defeat;
    }
    public boolean isWin() {
        return win;
    }

    // 战败判定
    private boolean isDefeat(List<Entity> activeList) {
        for(Entity e : activeList) {
            if(e.getType().equals("player") && e.getHP() != 0) {
                return false;
            }
        }
        this.defeat = true;
        return true;
    }

    // 胜利判定
    private boolean isWin(List<Entity> activeList) {
        for(Entity e : activeList) {
            if(e.getType().equals("enemy") && e.getHP() != 0) {
                return false;
            }
        }
        this.win = true;
        return true;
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
        // 胜利或战败时无法combat
        if (isWin() || isDefeat()) {
            throw new IllegalStateException("Combat finished.");
        }

        CombatResult result;
        // 根据下标取得行动者
        Entity actor = getCurrentActor();
        // 获得还活着的实体
        List<Entity> activeList = getActiveList();
        // actor选择行动类型
        CombatOption combatOption = actor.selectCombatOption();
        // actor选择行动选项
        Action action = actor.selectAction();
        // 根据activeList和action取得目标（通过action范围取得之机能未实现）
        List<Entity> targets = actor.selectTargetFrom(activeList, action);

        switch (combatOption) {
            case BATTLE -> {
                result = battle(actor, targets, action);
            }
            case ITEM -> {
                System.out.println("developing");
                result = null;
            }
            default -> throw new IllegalArgumentException("Invalid combat option: " + combatOption.name());
        }

        if (!isWin(activeList) && !isDefeat(activeList)) {
            advanceTurn();
        }

        // for(Entity actor : activeList) {
        //     // 注意顺序
        //     // 行动判定
        //     if(!actor.isDead()) {
        //         CombatOption combatOption = actor.selectCombatOption();
        //         Action action = actor.selectAction();
        //         List<Entity> targets = actor.selectTargetFrom(activeList, action);

        //         switch (combatOption) {
        //             case BATTLE -> {
        //                 results.add(battle(actor, targets, action));
        //             }
        //             case ITEM -> {
        //                 System.out.println("developing");
        //             }
        //         }
        //         // 死亡检测
        //         if(isWin(activeList) || isDefeat(activeList)) {
        //             break;
        //         }
        //     }
        // }
        return result;
    }

    public CombatResult battle(Entity actor, List<Entity> targets, Action action) {
        return this.battleAct.battle(actor, targets, action);
    }

    public int getRound() {
        return round;
    }
}