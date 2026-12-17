package entity;

public class CombatTest {
    public static void main(String[] args) {
        Combat combat = new Combat();
        Entity player = new Entity("You", EntityPreset.WARRIOR);
        Entity slime = new Entity("Slime", EntityPreset.MONSTER);

        combat.combat(player, slime, Actions.COMMON_ATTACK);
        combat.combat(player, slime, Actions.HEAVY_ATTACK);
        combat.combat(player, slime, Actions.HEALING);
    }

    
}

// 修改entity的权限在这个里面
class Combat {

    public void combat(Entity actor, Entity target, EntityAction action) {
        System.out.println("========================");
        System.out.println(target.getName() + " current HP: " + target.getHP());
        EffectInfo effect = actor.execute(target, action);
        System.out.println(actor.getName() + " " + effect.getType() + " " + target.getName() + " " + effect.getName());
        // 扣血或回血
        target.takeDamage(effect.getDamage());
        System.out.println(target.getName() + " take " + target.getHP() + " damage.");
        System.out.println(target.getName() + " remaining HP: " + target.getHP());
        System.out.println("========================");
    }

}