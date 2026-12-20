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
            // 战斗前进行胜负检测
            if(combat.isDefeat()) {
                return 0;
            } else if(combat.isWin()) {
                return 1;
            }
            // 内部变量防止储存上一次的信息
            //
            CombatResult result = combat.act();
            output.render(result);
        }
    }
}