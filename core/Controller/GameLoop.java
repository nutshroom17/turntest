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
import combat.CombatSystem.CombatResult;
 

public class GameLoop{
    List<Entity> entities;
    EntityManager entityManager;
    CombatResult result;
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

    public int update() {
        while(true) {
            // 控制台推进
            stepByInput(actor, target);
            output.render(result);
            if(entityManager.isPlayerDead(target)) {
                return 0;
            } else if(entityManager.isTargetDead(target)) {
                return 1;
            }
        }
    }

    public void stepByInput(Entity actor, Entity target) {
        try{
            CombatOption combatPhase = input.selectCombatOption();
            Action action = input.selectAction();
            // 战斗
            result = combat.actByInput(actor, target, combatPhase, action);
        } catch (IOException e) {
            System.out.println(e);
            System.out.println("===============");
            System.out.println("Invalid input.");
            System.out.println("===============");
        }
    }
}