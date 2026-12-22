package combat;

import java.util.List;

import asset.action.Actions;

import java.util.ArrayList;

import console.ConsoleInput;
import entity.Entity;
import entity.data.EntityPreset;

// public class CombatTest {
//     public static void main(String[] args) {
//         List<Entity> entities = new ArrayList<>();
//         Entity player = new Entity("You", EntityPreset.WITCH);
//         entities.add(player);
//         Entity slime = new Entity("Slime", EntityPreset.MONSTER);
//         entities.add(slime);
//         CombatSystem combat = new CombatSystem(entities);
//         combat.battle(player, slime, Actions.COMMON_ATTACK);
//         // combat.battle(player, slime, Actions.HEAVY_ATTACK);
//         // combat.battle(slime, player, Actions.HEAVY_ATTACK);
//         // combat.battle(player, slime, Actions.HEALING);
//         // combat.battle(slime, player, Actions.COMMON_ATTACK);
//         // combat.battle(player, slime, Actions.GOD_BLESSING);
//         // ConsoleInput input = new ConsoleInput("I");
//     }
// }