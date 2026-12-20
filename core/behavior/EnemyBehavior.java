package behavior;

import java.util.List;
import java.util.ArrayList;

import console.ConsoleInput;
import console.CombatOption;
import action.Action;
import action.Actions;
import entity.Entity;

import java.io.IOException;

public class EnemyBehavior implements Behavior {
    ConsoleInput input;
    public EnemyBehavior() {
        input = new ConsoleInput();
    }
    @Override
    public EnemyBehavior setName(String name) {
        input.setName(name);
        return this;
    }

    @Override
    public CombatOption selectCombatOption() {
        return CombatOption.BATTLE;
    };
    @Override
    public Action selectAction() throws IOException {
        return Actions.COMMON_ATTACK;
    };
    @Override
    public List<Entity> selectTargetFrom(List<Entity> entities, Action action, String type) {
        List<Entity> targets = new ArrayList<>();
        for(Entity target : entities) {
            if(!target.getType().equals(type) && !target.isDead()) {
                targets.add(target);
                break;
            }
        }
        return List.copyOf(targets);
    }
}