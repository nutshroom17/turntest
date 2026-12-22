package entity.enemy;

import entity.Behavior;
import entity.Entity;
import entity.data.EntityPreset;

public class Enemy extends Entity {
    public Enemy(String name, EntityPreset preset, Behavior behavior) {
        super(name, preset, behavior);
    }
}