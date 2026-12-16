package entity;
import combat.ActionResult;

public class CombatTest {
    public static void main(String[] args) {
        Combat combat = new Combat();
        Entity player = new Entity("You", EntityPreset.WARRIOR);
        Entity slime = new Entity("Slime", EntityPreset.MONSTER);

        combat.combat(player, slime);
        combat.combat(player, slime);
        combat.combat(player, slime);
    }

    
}

class Combat {
    public void combat(Entity actor, Entity target) {
        System.out.println(target.getName() + " HP = " + target.getHP());
        ActionResult result = actor.execute(target, Action.ATTACK);
        target.takeDamage(result.getDamage());
        System.out.println(target.getName() + " HP = " + target.getHP());
    }
}