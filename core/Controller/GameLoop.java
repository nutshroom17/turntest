package controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import asset.action.Actions;
import asset.definition.ActionDefinition;
import entity.Entity;
import entity.data.EntityPreset;
import combat.CombatSystem;
import console.ActionOption;
import console.CombatOption;
import console.ConsoleInput;
import console.ConsoleOut;
import console.Danjon3Remaster;
import combat.Result.CombatResult;
 

public class GameLoop{
    EntityManager entityManager;
    CombatSystem combat;
    ConsoleInput input;
    ConsoleOut output;
    Danjon3Remaster scenario;
    GameSession session;
    public GameLoop() {
        entityManager = new EntityManager();
        output = new ConsoleOut();
        scenario = new Danjon3Remaster();
        session = new GameSession(entityManager, scenario);
    }

    public int update() throws IOException {
        // 关卡循环
        while(!session.isClear()) {

            // 开始当前关卡
            session.startStage();

            // 设置新战斗
            combat = new CombatSystem(entityManager.combatLineup());

            // 开始战斗
            int outcome = combat();

            // 玩家嗝屁判定
            if(outcome == 0) return 0;

            // 推进关卡
            session.advanceStage();
        }
        // 全清空且没嗝屁自动判赢
        return 1;
    }

    public int combat() throws IOException {
        // 战斗循环
        while(true) {
            // 内部变量防止储存上一次的信息
            CombatResult result = combat.act();
                // System.out.println(result);
            output.render(result);
            // 战斗前进行胜负检测
            if(combat.isDefeat()) {
                return 0;
            } else if(combat.isWin()) {
                return 1;
            }
        }
    }
}