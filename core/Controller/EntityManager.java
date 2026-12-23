package controller;

import java.util.ArrayList;
import java.util.List;

import asset.action.Actions;
import asset.definition.ActionDefinition;
import asset.equipment.Equipment;
import asset.equipment.Equipments;
import asset.equipment.Equipment.EquipmentSlot;
import asset.inventory.InventoryEntry;
import asset.item.Items;
import entity.Entity;
import entity.data.EntityPreset;
import entity.data.EntitySnapshot;
import entity.enemy.Enemy;
import entity.enemy.EnemyBehavior;
import entity.sofia.Sofia;
import entity.sofia.SofiaBehavior;
import console.ConsoleInput;
import asset.definition.EquipmentDefinition;
import asset.definition.Item;

public class EntityManager {
    private ConsoleInput input;
    private final List<Entity> entities;
    private final Sofia player;
    public EntityManager() {
        this.entities = new ArrayList<>();
        this.input = new ConsoleInput();
        player = new Sofia(
            "You",
            EntityPreset.WITCH,
            new SofiaBehavior(this.input)
        );
        this.entities.add(player);
    }

    public void recoverPlayer() {
        player.heal(999);
    }
    private void clean() {
        this.entities.removeIf(e -> e.isDead() && !e.getType().equals("player"));
    }

    public EntityManager round1() {

        player.addCard(Actions.COMMON_ATTACK);
        player.addCard(Actions.SHIELD_ATTACK);
        player.addCard(Actions.GAIN_SHIELD);

        player.addItem(Items.MOONLIGHT_HERB, 3069);
        
        Equipment asitem = new Equipment(Equipments.DOMINATOR);

        asitem.insert(Actions.RAILGUN, 1);

        player.addToInventory(asitem);
        
        Equipment cheater = new Equipment(Equipments.WOOD_STAFF);
        cheater.insert(Actions.GOD_BLESSING, 1);
        player.equip(cheater);

        Equipment cheater2 = new Equipment(Equipments.DOMINATOR);
        cheater2.insert(Actions.GOD_BLESSING, 1);
        player.equip(cheater2);

        clean();
        player.recover();
        this.entities.add(new Enemy(
            "Slime",
            EntityPreset.MONSTER,
            new EnemyBehavior()
        ));
        return this;
    }

    public EntityManager round2() {
        clean();

        Equipment myHat = new Equipment(Equipments.COMMON_WITCH_HAT);
        myHat.insert(Actions.HEALING,1);
        player.equip(myHat);

        player.recover();

        this.entities.add(new Enemy(
            "Alien",
            EntityPreset.ALIEN,
            new EnemyBehavior()
        ));
        return this;
    }

    public EntityManager round3() {
        clean();

        player.removeCard(Actions.COMMON_ATTACK);

        player.getEquipment(EquipmentSlot.HEAD)
        .remove(1);

        player.getEquipment(EquipmentSlot.HEAD)
        .insert(Actions.GOD_BLESSING, 1);

        // Equipment mrQuin = new Equipment(Equipments.DARK_SWORD);
        // mrQuin.insert(Actions.SWEEP, 1);
        // mrQuin.insert(Actions.HEAVY_ATTACK, 2);
        // player.equip(mrQuin);

        player.recover();
        
        this.entities.add(new Enemy(
            "Demon King",
            EntityPreset.DEMON_KING,
            new EnemyBehavior()
        ));

        this.entities.add(new Enemy(
            "takopi",
            EntityPreset.ALIEN,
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