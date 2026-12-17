package controller;

import java.util.ArrayList;
import java.util.List;

import entity.Entity;
import entity.EntityPreset;

public class EntityManager {
    private final List<Entity> entities;
    public EntityManager() {
        this.entities = new ArrayList<>();

        this.entities.add(new Entity(
            "You",
            EntityPreset.WARRIOR
        ));
        this.entities.add(new Entity(
            "Slime",
            EntityPreset.MONSTER
        ));
    }

    // 目前只能取第一组战斗
    public Entity getActor() {
        for(Entity entity : entities) {
            if(entity != null) {
                return entity;
            }
        }
        throw new IllegalArgumentException("No entity.");
    }

    public Entity getTarget() {
        for(Entity entity : entities) {
            if(entity != null && !getActor().getType().equals(entity.getType())) {
                return entity;
            }
        }
        throw new IllegalArgumentException("No target.");
    }

    public boolean isPlayerDead(Entity e) {
        if(e.getType().equals("player") && e.getHP() == 0) {
            return true;
        }
        return false;
    }
    public boolean isTargetDead(Entity e) {
        if(!e.getType().equals("player") && e.getHP() == 0) {
            return true;
        }
        return false;
    }
}