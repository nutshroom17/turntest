package controller;

import java.io.BufferedReader;
import java.io.IOException;

import action.ActionPhase;
import action.Actions;
import entity.Entity;
import entity.EntityPreset;
import combat.CombatPhase;
import combat.CombatSystem;
import console.ConsoleInput;
 

public class GameLoop{
    private int count = 1;
    CombatSystem combat;
    ConsoleInput input;
    Entity player;
    Entity slime;
    public GameLoop() {
        this.combat = new CombatSystem();
        player = new Entity("You", EntityPreset.WARRIOR);
        slime = new Entity("Slime", EntityPreset.MONSTER);
        input = new ConsoleInput(player.getName());
    }

    public int update() {
        boolean isEnd = false;
        while(!isEnd) {
            isEnd = step(player, slime);
            if(player.isDead()) {
                return 0;
            } else if(slime.isDead()) {
                return 1;
            }
        }
        return 1;
        
        // combat.battle(player, slime, Actions.COMMON_ATTACK);
        // combat.battle(player, slime, Actions.HEAVY_ATTACK);
        // combat.battle(slime, player, Actions.HEAVY_ATTACK);
        // combat.battle(player, slime, Actions.HEALING);
        // combat.battle(slime, player, Actions.COMMON_ATTACK);
        // combat.battle(player, slime, Actions.GOD_BLESSING);
    }

    // 控制台测试，暂未划分
    public boolean step(Entity actor, Entity target) {
        try{
            System.out.println("===============");
            System.out.println("[turn" + count + "]");
            System.out.println("===============");
            BufferedReader reader = input.input();

            input.printTypeList();
            String input1 = reader.readLine();
            CombatPhase combatPhase = input.chooseType(input1);
            if(combatPhase == null) {
                return false;
            }

            input.printActionList();
            // String input2 = input.input().readLine();
            String input2 = reader.readLine();
            ActionPhase actionPhase = input.chooseAction(input2);
            if(actionPhase == null) {
                return false;
            }

            // 战斗
            combat.actByInput(actor, target, combatPhase, actionPhase, count);
            Thread.sleep(2000);
            // 暂时为反击设定
            if(target.isDead()) {
                return true;
            }
            combat.battle(target, actor, Actions.COMMON_ATTACK, count);
            Thread.sleep(2000);
            count++;
            return false;
        } catch (IOException | InterruptedException e) {
            System.out.println(e);
            System.out.println("===============");
            System.out.println("Invalid input.");
            System.out.println("===============");
            return false;
        }
    }
}