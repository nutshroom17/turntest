package javaLab.Generics.Component;

public class GodsPunishment implements Effect<Enemy> {

    @Override
    public void apply(Enemy target) {
        target.takeDamage(10);
    }
}