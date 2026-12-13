package Controller;

import java.util.ArrayList;
import java.util.List;
import Entity.Entity;
import Entity.EntityPreset;

public class EntityManager {
    private List<Entity> entities;
    public EntityManager() {
        this.entities = new ArrayList<>();

        this.entities.add(new Entity(
            "You",
            EntityPreset.WARRIOR
        ));

        this.entities.add(new Entity(
            "Goblin",
            EntityPreset.MONSTER
        ));
        this.entities.add(new Entity(
            "Slime",
            EntityPreset.MONSTER
        ));
    }
    public List<Entity> getEntities() {
        return entities;
    }
    public void setEntities(List<Entity> entities) {
        this.entities = entities;
    }
}