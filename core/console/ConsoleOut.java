package console;

import combat.Result.CombatResult;
import combat.Result.EffectResult;
import entity.data.EntityInfo;
import entity.data.EntitySnapshot;

public class ConsoleOut {

    public void render(CombatResult result) {
        try{
            System.out.println("========================");
            for(EntitySnapshot e : result.beforeAction()) {
                System.out.println(e.name() + " current HP: " + e.HP() + " / " + e.MaxHP() + " SHD: " + e.SHD() + " STA: " + e.STA());
            }
            System.out.println("> ");
            System.out.println("> " + result.actor().name() + " active.");
            System.out.println(" > " + result.actionName());
            for(EffectResult effectResult : result.effectResults()) {
                System.out.println(" > " + result.actor().name() + " used " + result.actionName() + " on " + effectResult.recipient().name());
                switch (effectResult.type()) {
                    case DAMAGE -> {
                        System.out.println("  > " + effectResult.recipient().name() + " take " + effectResult.amounts() + " damage.");
                        System.out.println("   > " + effectResult.recipient().name() + " remaining HP: " + effectResult.recipient().HP() + " / " + effectResult.recipient().MaxHP() + " SHD: " + effectResult.recipient().SHD());
                        if(effectResult.recipient().HP() == 0 && effectResult.isKilled()) {
                            System.out.println("*****************");
                            System.out.println(effectResult.recipient().name() + " dead.");
                            System.out.println("*****************");
                        }
                    }
                    case HEALING -> {
                        System.out.println("  > " + effectResult.recipient().name() + " get " + effectResult.amounts() + " healing.");
                        System.out.println("   > " + effectResult.recipient().name() + " remaining HP: " + effectResult.recipient().HP() + " / " + effectResult.recipient().MaxHP() + " SHD: " + effectResult.recipient().SHD());
                    }
                    case SHIELD_UP -> {
                        System.out.println("  > " + effectResult.recipient().name() + " get " + effectResult.amounts() + " shield.");
                        System.out.println("   > " + effectResult.recipient().name() + " remaining HP: " + effectResult.recipient().HP() + " / " + effectResult.recipient().MaxHP() + " SHD: " + effectResult.recipient().SHD());
                    }
                }
            }
            System.out.println(result.actor().name() + " current HP: " + result.actor().HP() + " / " + result.actor().MaxHP() + " SHD: " + result.actor().SHD() + " STA: " + result.actor().STA());
            System.out.println("========================");
            System.out.println("");
            Thread.sleep(2000);
        } catch(InterruptedException e) {

        }
    }
}