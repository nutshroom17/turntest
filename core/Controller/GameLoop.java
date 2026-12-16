// package controller;

// import java.io.BufferedReader;
// import java.io.IOException;
// import java.io.InputStreamReader;
// import java.util.ArrayList;
// import java.util.Comparator;
// import java.util.List;

// import entity.Entity;
// import combat.AttackResolt;
 

// public class GameLoop{
//     private int turn;
//     private EntityManager entityManager;

//     public GameLoop() {
//         this.turn = 1;
        
//     }

//     public int update() {
//         entityManager = new EntityManager();
//         List<Entity> entities = entityManager.getEntities();
//         boolean battling = true;

//         BufferedReader line = new BufferedReader(new InputStreamReader(System.in));
//         while(battling) {
//             try {
//             battling = false;
//             // 待行动名单
//             List<Entity> activeList = new ArrayList<>();
//             for(Entity entity : entities) {
//                 // entity instanceof Enemy enemy
//                 if(!entity.getStats().isDead()) {
//                     // 敌人名单
                    
//                     activeList.add(entity);
//                     // 己方名单
//                 }
                
//             }

//             // 决定行动顺序
//             if(activeList.size() > 0) {
//                 activeList.sort(Comparator.comparingInt((Entity e) -> e.getStats().getSpeed()).reversed());
//             }

//             // 行为
//             for(Entity actor : activeList) {
//                 for(Entity target : activeList) {
//                     if(actor != target && !actor.getType().equals(target.getType()) &&
//                         !actor.getStats().isDead() && !target.getStats().isDead()) {
//                         // 攻击行为(备注：可能会制作通用resolt，统一结算)
//                         AttackResolt attackResolt = actor.attack(target);
//                         target.getDamage(attackResolt);

//                         System.out.println("");
//                         System.out.println("==================");
//                         System.out.println("[Turn" + this.turn + "]");
//                         System.out.println(actor.getName() + " has attacked " + target.getName() + ".");

//                         // 伤害判定
//                         int afterHP = Math.max(target.getStats().getHP() - attackResolt.getDamage(), 0);
//                         target.getStats().setHP(afterHP);
//                         System.out.println(target.getName() + " get " + attackResolt.getDamage() + " damage.");
//                         System.out.println("Remaining HP: " + target.getStats().getHP());
//                         System.out.println("==================");
//                         System.out.println("");
//                         line.readLine();
//                         // 死亡判定
//                         if(target.getStats().getHP() <= 0) {
//                             entities.removeIf(e -> e.equals(target));
//                             // activeList = entities;

//                             System.out.println("==================");
//                             System.out.println(target.getName() + " dead.");
//                             System.out.println("==================");
//                             if(target.getType().equals("teammate")) {
//                                 return 0;
//                             }
//                         }
//                     }
//                     break;
                    
//                 }
//             }
//             // 歼灭判定
//             for(Entity entity : entities) {
//                 if(entity.getType().equals("enemy")) {
//                     battling = true;
//                 }
//             }
//             this.turn++;
//             } catch (IOException e) {
//                 e.printStackTrace();
//             }
//         }
//         return 1;
//     }
// }