package console;

import java.util.ArrayList;
import java.util.List;

import controller.EntityManager;
import entity.Entity;
import entity.data.EntitySnapshot;

public class Danjon3Remaster {
    EntityManager entityManager;
    EntitySnapshot player;
    public Danjon3Remaster() {
        
    }
    public void setChar(EntityManager entityManager) {
        this.entityManager = entityManager;
    }
    public boolean scenario1() {
        try {
            // EntitySnapshot player = this.entityManager.getPlayer();
            List<EntitySnapshot> enemies = this.entityManager.getEnemies();
            // System.out.println("Today is a beautiful day.");
            // Thread.sleep(2000);
            // System.out.println(player.name() + " is walking around the woods.");
            // Thread.sleep(2000);
            // System.out.println("The undergrowth over there sounds like strange.");
            // Thread.sleep(2000);
            for(EntitySnapshot e : enemies) {
                System.out.println("The " + e.name() + " appeared.");
                System.out.println("HP " + e.HP() + " / " + e.MaxHP() + " SHD " + e.SHD());
                Thread.sleep(1500);
                if(!e.spawn().equals("")) {
                    System.out.println(e.spawn());
                    Thread.sleep(1500);
                }
            }
            player = this.entityManager.getPlayer();
            System.out.println(player.name() + " HP " + player.HP() +" / " + player.MaxHP() + " SHD " + player.SHD() + " STA " + player.STA());
            // System.out.println("That's time to protect the peace of the world.");
            return true;
        } catch(InterruptedException e) {
            return false;
        }
    }
    public boolean scenario2() {
        try {
            List<EntitySnapshot> enemies = this.entityManager.getEnemies();
            for(EntitySnapshot e : enemies) {
                System.out.println("The " + e.name() + " appeared.");
                System.out.println("HP " + e.HP() + " SHD " + e.SHD());
                Thread.sleep(1500);
                if(!e.spawn().equals("")) {
                    System.out.println(e.spawn());
                    Thread.sleep(1500);
                }
            }
            player = this.entityManager.getPlayer();
            System.out.println(player.name() + "HP " + player.HP() + " SHD " + player.SHD());
            return true;
        } catch(InterruptedException e) {
            return false;
        }
    }
    public boolean scenario3() {
        try {
            List<EntitySnapshot> enemies = this.entityManager.getEnemies();
            for(EntitySnapshot e : enemies) {
                System.out.println("The " + e.name() + " appeared.");
                System.out.println("HP " + e.HP() + " SHD " + e.SHD());
                Thread.sleep(1500);
                if(!e.spawn().equals("")) {
                    System.out.println(e.spawn());
                    Thread.sleep(1500);
                }
            }
            player = this.entityManager.getPlayer();
            System.out.println(player.name() + " HP " + player.HP() + " SHD " + player.SHD());
            return true;
        } catch(InterruptedException e) {
            return false;
        }
    }
}