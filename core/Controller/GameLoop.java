package controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import action.Actions;
import action.Action;
import entity.Entity;
import entity.EntityPreset;
import combat.CombatSystem;
import console.ActionOption;
import console.CombatOption;
import console.ConsoleInput;
import console.ConsoleOut;
import combat.Result.CombatResult;
 

public class GameLoop{
    List<Entity> entities;
    EntityManager entityManager;
    CombatSystem combat;
    ConsoleInput input;
    ConsoleOut output;
    Entity actor;
    Entity target;
    public GameLoop() {
        entityManager = new EntityManager();
        combat = new CombatSystem();
        actor = entityManager.getActor();
        target = entityManager.getTarget();
        input = new ConsoleInput(actor.getName());
        output = new ConsoleOut();
    }

    public int update() throws IOException  {
        while(true) {
            // 内部变量防止储存上一次的信息
            CombatResult result = stepByInput(actor, target);
            output.render(result);

            // 死亡检测
            if(entityManager.isPlayerDead(actor)) {
                return 0;
            } else if(entityManager.isTargetDead(target)) {
                return 1;
            }
        }
    }

    public CombatResult stepByInput(Entity actor, Entity target) throws IOException {
        while(true) {
            CombatOption option = input.selectCombatOption();
            // 在此处检测Item
            if(option == CombatOption.ITEM) {
                System.out.println("===============");
                System.out.println("Sorry. \"" + option.getName() + "\" developing.");
                System.out.println("===============");
                System.out.println();
                continue;
            }
            Action action = input.selectAction();
            // 战斗
            return actByInput(actor, target, option, action);
        }
    }

    public CombatResult actByInput(Entity actor, Entity target, CombatOption combatPhase, Action action) {
        switch (combatPhase) {
            case BATTLE -> {
                return combat.battle(actor, target, action);
            }
            case ITEM -> {
                System.out.println("developing");
            }
        }
        return null;
    }
}