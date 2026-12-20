package combat;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import action.Action;
import entity.Entity;

import combat.Result.*;
import console.CombatOption;

public class CombatSystem {
    List<Entity> entities;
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

    public List<CombatResult> act() {
        List<Entity> activeList = getActiveList();
        List<CombatResult> results = new ArrayList<>();
        for(Entity actor : activeList) {
            // 注意顺序
            // 行动判定
            if(!actor.isDead()) {
                for(Entity target : activeList) {
                    if(!target.isDead() && !actor.getType().equals(target.getType())) {
                        CombatOption combatOption = actor.getBehavior().selectCombatOption();
                        Action action = actor.getBehavior().selectAction();

                        switch (combatOption) {
                            case BATTLE -> {
                                results.add(battle(actor, target, action));
                            }
                            case ITEM -> {
                                System.out.println("developing");
                            }
                        }
                        // 死亡检测
                        if(isWin(activeList) || isDefeat(activeList)) {
                            break;
                        }
                    }
                }
            }
        }
        round++;
        return results;
    }

    public CombatResult battle(Entity actor, Entity target, Action action) {
        return this.battleAct.battle(actor, target, action);
    }

    public int getRound() {
        return round;
    }
}