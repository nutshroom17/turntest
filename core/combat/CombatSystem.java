package combat;

import action.Action;
import entity.Entity;

import combat.Result.*;

public class CombatSystem {
    private int turn = 1;
    private Battle battleAct;
    public CombatSystem() {
        battleAct = new Battle();
    }

    // 行动：Battle
    // 委托Battle类
    public CombatResult battle(Entity actor, Entity target, Action action) {
        turn++;
        return this.battleAct.battle(actor, target, action);
    }

    public int getTurn() {
        return turn;
    }
}