package javaLab.Generics.Demo;

import javaLab.Generics.Component.Box;
import javaLab.Generics.Component.Entity;

public class BoxDemo {
    public void execute() {
        Entity entity = new Entity("Test name.");
        Box<String> box1 = new Box<>("test");
        Box<Integer> box2 = new Box<>(123);
        Box<Entity> box3 = new Box<>(entity);
        System.out.println("======================");
        System.out.println("[demo1]");
        System.out.println(box1.getValue());
        System.out.println(box2.getValue());
        System.out.println(box3.getValue().getName());
        System.out.println("======================");
        
    }
}