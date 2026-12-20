package console;

import combat.Result.CombatResult;
import combat.Result.EffectResult;

import entity.EntityInfo;
import entity.EntitySnapshot;

public class ConsoleOut {

    public void render(CombatResult result) {
        try{
            System.out.println("========================");
            for(EntitySnapshot e : result.beforeAction()) {
                System.out.println(e.name() + " current HP: " + e.HP());
            }
            System.out.println("> ");
            System.out.println("> " + result.actor().name() + " active.");
            
            for(EffectResult effectResult : result.effectResults()) {
                System.out.println(" > " + result.actor().name() + " used " + result.actionName() + " on " + effectResult.recipient().name());
                switch (effectResult.type()) {
                    case DAMAGE -> {
                        System.out.println("  > " + effectResult.recipient().name() + " take " + effectResult.amount() + " damage.");
                        System.out.println("   > " + effectResult.recipient().name() + " remaining HP: " + effectResult.recipient().HP());
                        if(effectResult.recipient().HP() == 0) {
                            System.out.println("*****************");
                            System.out.println(effectResult.recipient().name() + " dead.");
                            System.out.println("*****************");
                        }
                    }
                    case HEALING -> {
                        System.out.println("  > " + effectResult.recipient().name() + " get " + effectResult.amount() + " healing.");
                        System.out.println("   > " + effectResult.recipient().name() + " remaining HP: " + effectResult.recipient().HP());
                    }
                }
            }
            System.out.println("========================");
            System.out.println("");
            Thread.sleep(2000);
        } catch(InterruptedException e) {

        }
    }
}