package javaLab.Generics.Demo;

import javaLab.Generics.Component.Entity;
import javaLab.Generics.Component.GodsPunishment;
import javaLab.Generics.Component.Effect;
import javaLab.Generics.Component.Enemy;

public class GenericsInterfaceDemo {
    private ExtendsDemo entitiesBox;
    private Effect<Enemy> godsPunishment;
    
    public GenericsInterfaceDemo() {
        this.entitiesBox = new ExtendsDemo();
        this.godsPunishment = new GodsPunishment();
    }

    public void execute() {
        System.out.println("======================");
        System.out.println("[demo4]");
        for(Enemy entity : entitiesBox.combatLineup(Enemy.class)) {
            godsPunishment.apply(entity);
        }
        System.out.println("======================");
    }
}