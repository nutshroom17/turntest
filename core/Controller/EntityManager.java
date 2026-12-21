package controller;

import java.util.ArrayList;
import java.util.List;

import action.Action;
import action.Actions;
import entity.Entity;
import entity.EntityPreset;
import entity.EntitySnapshot;
import behavior.EnemyBehavior;
import behavior.PlayerBehavior;
import console.ConsoleInput;
import equipment.Equipment;
import equipment.Equipments;

public class EntityManager {
    private ConsoleInput input;
    private final List<Entity> entities;
    private final Entity player;
    public EntityManager() {
        this.entities = new ArrayList<>();
        this.input = new ConsoleInput();
        player = new Entity(
            "You",
            EntityPreset.WITCH,
            new PlayerBehavior(this.input)
        );
        this.entities.add(player);
    }

    public void recoverPlayer() {
        player.heal(999);
    }
    private void clean() {
        this.entities.removeIf(e -> e.isDead() && !e.getType().equals("player"));
    }

    public EntityManager firstRound() {
        clean();
        recoverPlayer();

        player.equip(
            new Equipment(Equipments.DARK_SWORD)
            .insert(Actions.GOD_PUNISHMENT)
        );

        this.entities.add(new Entity(
            "Alien",
            EntityPreset.ALIEN,
            new EnemyBehavior()
        ));
        return this;
    }

    public EntityManager secondRound() {
        clean();
        recoverPlayer();
        this.entities.add(new Entity(
            "Demon King",
            EntityPreset.DEMON_KING,
            new EnemyBehavior()
        ));
        return this;
    }

    public List<Entity> combatLineup() {
        return List.copyOf(this.entities);
    }

    public List<EntitySnapshot> getSnapshots() {
        List<EntitySnapshot> snapshots = this.entities.stream()
        .map(Entity::takeSnapshot)
        .toList();
        return List.copyOf(snapshots);
    }

    public List<EntitySnapshot> getEnemies() {
        // List.Of / copyOf 不可变
        List<EntitySnapshot> enemies = new ArrayList<>(getSnapshots());
        enemies.removeIf(e -> e.type().equals("player"));
        return List.copyOf(enemies);
    }

    public EntitySnapshot getPlayer() {
        return this.player.takeSnapshot();
    }
}