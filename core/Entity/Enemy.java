package entity;

import behavior.Behavior;

public class Enemy extends Entity {
    public Enemy(String name, EntityPreset preset, Behavior behavior) {
        super(name, preset, behavior);
    }
}