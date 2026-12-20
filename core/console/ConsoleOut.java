package console;

import combat.CombatSystem.CombatResult;
import combat.CombatSystem.EffectResult;

public class ConsoleOut {
    // CombatResult result;
    // public ConsoleOut(CombatResult result) {
    //     this.result = result;
    // }

    public void render(CombatResult result) {
        try{
            System.out.println("> " + result.actor().getName() + " active.");
            
            for(EffectResult effectResult : result.effectResults()) {
                System.out.println(" > " + result.actor().getName() + " used " + result.actionName() + " on " + effectResult.recipient().getName());
                switch (effectResult.type()) {
                    case DAMAGE -> {
                        System.out.println("  > " + effectResult.recipient().getName() + " take " + effectResult.amount() + " damage.");
                        System.out.println("   > " + effectResult.recipient().getName() + " remaining HP: " + effectResult.recipient().getHP());
                    }
                    case HEALING -> {
                        System.out.println("  > " + effectResult.recipient().getName() + " get " + effectResult.amount() + " healing.");
                        System.out.println("   > " + effectResult.recipient().getName() + " remaining HP: " + effectResult.recipient().getHP());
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