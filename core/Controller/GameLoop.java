package Controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import Entity.Entity;
 

public class GameLoop{
    private int turn;
    private EntityManager entityManager;

    public GameLoop() {
        this.turn = 1;
        
    }

    public int update() {
        entityManager = new EntityManager();
        List<Entity> entities = entityManager.getEntities();
        boolean battling = true;

        BufferedReader line = new BufferedReader(new InputStreamReader(System.in));
        while(battling) {
            try {
            battling = false;
            // 待行动名单
            List<Entity> activeList = new ArrayList<>();
            for(Entity entity : entities) {
                if(!entity.getStats().isDead()) {
                    activeList.add(entity);
                }
            }

            // 决定行动顺序
            if(activeList.size() > 0) {
                activeList.sort(Comparator.comparingInt((Entity e) -> e.getStats().getSpeed()).reversed());
            }

            // 行为
            for(Entity actor : activeList) {
                actor.getStats().setActive(true);
                for(Entity target : activeList) {
                    if(actor != target && !actor.getType().equals(target.getType()) &&
                        !actor.getStats().isDead() && !target.getStats().isDead() && 
                        actor.getStats().isActive()) {
                        // 攻击行为
                        AttackResolt attackResolt = actor.attack(target);
                        actor.getStats().setActive(false);
                        System.out.println("");
                        System.out.println("==================");
                        System.out.println("[Turn" + this.turn + "]");
                        System.out.println(actor.getName() + " has attacked " + target.getName() + ".");

                        // 伤害判定
                        int afterHP = Math.max(target.getStats().getHP() - attackResolt.getDamage(), 0);
                        target.getStats().setHP(afterHP);
                        System.out.println(target.getName() + " get " + attackResolt.getDamage() + " damage.");
                        System.out.println("Remaining HP: " + target.getStats().getHP());
                        System.out.println("==================");
                        System.out.println("");
                        line.readLine();
                        // 死亡判定
                        if(target.getStats().getHP() <= 0) {
                            target.getStats().setDead(true);
                            entities.removeIf(e -> e.equals(target));
                            // activeList = entities;

                            System.out.println("==================");
                            System.out.println(target.getName() + " dead.");
                            System.out.println("==================");
                            if(target.getType().equals("player")) {
                                return 0;
                            }
                        }
                    }
                    if(!actor.getStats().isActive()) {
                        break;
                    }
                }
            }
            // 歼灭判定
            for(Entity entity : entities) {
                if(entity.getType().equals("monster")) {
                    battling = true;
                }
            }
            this.turn++;
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return 1;
    }
}