package javaLab.Generics.Demo;

import java.util.ArrayList;
import java.util.List;

import javaLab.Generics.Component.Entity;
import javaLab.Generics.Component.Player;
import javaLab.Generics.Component.Enemy;

public class ExtendsDemo {
    private List<Entity> entities;
    public ExtendsDemo() {
        this.entities = new ArrayList<>();
        this.entities.add(new Player("Warrior"));
        this.entities.add(new Enemy("Slime"));
        this.entities.add(new Player("Wizard"));
        this.entities.add(new Enemy("Bandit"));
        this.entities.add(new Enemy("Goblin"));
        this.entities.add(new Enemy("Vampire"));
        this.entities.add(new Player("Archer"));
        this.entities.add(new Player("Priest"));
        this.entities.add(new Enemy("Dragon"));
        this.entities.add(new Enemy("Harpy"));
    }

    public void execute() {
        System.out.println("======================");
        System.out.println("[demo3]");
        List<Enemy> enemies = combatLineup(Enemy.class);
        List<Player> players = combatLineup(Player.class);
        System.out.println("[Enemy list]");
        for (Enemy enemy : enemies) {
            System.out.println("  [now entity] " + enemy.getName() + " [type] " + enemy.getClass().toString());
        }
        System.out.println("[Player list]");
        for (Player player : players) {
            System.out.println("  [now entity] " + player.getName() + " [type] " + player.getClass().toString());
        }
        System.out.println("======================");
    }

    public <T extends Entity> List<T> combatLineup(Class<T> type) {
        List<T> resultList = new ArrayList<>();
        for (Entity entity : entities) {
            if(type.isInstance(entity)) {
                resultList.add((type.cast(entity)));
            }
        }
        return resultList;
    }

    public List<Entity> getAllEntities() {
        return this.entities;
    }
}