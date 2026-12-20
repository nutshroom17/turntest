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
    public GameLoop() {
        entityManager = new EntityManager();
        entities = entityManager.getEntities();
        combat = new CombatSystem(entities);
        output = new ConsoleOut();
    }

    public int update() throws IOException  {
        while(true) {
            // 内部变量防止储存上一次的信息
            //
            List<CombatResult> results = combat.act();
            for(CombatResult result : results) {
                output.render(result);
            }


            // 胜负检测
            if(combat.isDefeat()) {
                return 0;
            } else if(combat.isWin()) {
                return 1;
            }
        }
    }

    // public CombatResult stepByInput(Entity actor, Entity target) throws IOException {
    //     while(true) {

    //         CombatOption option = input.selectCombatOption();
    //         // 在此处检测Item
    //         if(option == CombatOption.ITEM) {
    //             System.out.println("===============");
    //             System.out.println("Sorry. \"" + option.getName() + "\" developing.");
    //             System.out.println("===============");
    //             System.out.println();
    //             continue;
    //         }
    //         Action action = input.selectAction();
    //         // 战斗
    //         return actByInput(option, action);
    //     }
    // }

    // public CombatResult actByInput(CombatOption combatPhase, Action action) {
    //     switch (combatPhase) {
    //         case BATTLE -> {
    //             return combat.battle(action);
    //         }
    //         case ITEM -> {
    //             System.out.println("developing");
    //         }
    //     }
    //     return null;
    // }
}