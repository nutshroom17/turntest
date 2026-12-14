package javaLab.Generics.Demo;

import java.util.ArrayList;
import java.util.List;

import javaLab.Generics.Component.Entity;
import javaLab.Generics.Component.Player;
import javaLab.Generics.Component.Enemy;

public class ExtendsDemo {
    private List<Entity> entities;
    public ExtendsDemo() {
        this.entities = new ArrayList<>();
        this.entities.add(new Player());
        this.entities.add(new Enemy());
    }

    public void excute() {
        System.out.println("======================");
        System.out.println("[demo3]");
        for(Entity entity : this.entities) {
            showName(entity);
        }
        System.out.println("======================");
    }

    public static <T extends Entity> void showName(T entity) {
        System.out.println(entity.getName());
    }
}