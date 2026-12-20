package controller;

import java.util.ArrayList;
import java.util.List;

import entity.Entity;
import entity.EntityPreset;
import behavior.EnemyBehavior;
import behavior.PlayerBehavior;
import console.ConsoleInput;

public class EntityManager {
    private ConsoleInput input;
    private final List<Entity> entities;
    public EntityManager() {
        this.entities = new ArrayList<>();
        this.input = new ConsoleInput();

        this.entities.add(new Entity(
            "You",
            EntityPreset.WITCH,
            new PlayerBehavior(this.input)
        ));
        this.entities.add(new Entity(
            "Slime",
            EntityPreset.MONSTER,
            new PlayerBehavior(this.input)
        ));
        this.entities.add(new Entity(
            "Goblin",
            EntityPreset.MONSTER,
            new EnemyBehavior()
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

    public List<Entity> getEntities() {
        return this.entities;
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