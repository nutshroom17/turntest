package javaLab.Generics.Component;

public class Entity {
    private String name = "Entity for testing.";
    public Entity(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public void takeDamage(int damage) {
        System.out.println(this.name + " take " + damage + " damage.");
    }
}