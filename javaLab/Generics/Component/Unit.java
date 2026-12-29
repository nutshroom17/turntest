package javaLab.Generics.Component;

public class Unit {
    private String name = "Unit for testing.";
    public Unit(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public void takeDamage(int damage) {
        System.out.println(this.name + " take " + damage + " damage.");
    }
}