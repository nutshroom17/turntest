package combat;

import action.Actions;
import console.ConsoleInput;
import entity.Entity;
import entity.EntityPreset;

public class CombatTest {
    public static void main(String[] args) {
        CombatSystem combat = new CombatSystem();
        Entity player = new Entity("You", EntityPreset.WARRIOR);
        Entity slime = new Entity("Slime", EntityPreset.MONSTER);

        // combat.battle(player, slime, Actions.COMMON_ATTACK);
        // combat.battle(player, slime, Actions.HEAVY_ATTACK);
        // combat.battle(slime, player, Actions.HEAVY_ATTACK);
        // combat.battle(player, slime, Actions.HEALING);
        // combat.battle(slime, player, Actions.COMMON_ATTACK);
        // combat.battle(player, slime, Actions.GOD_BLESSING);
        ConsoleInput input = new ConsoleInput("I");
        input.printTypeList();
        input.printActionList();
    }
}