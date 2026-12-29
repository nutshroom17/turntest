package entity.enemy;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import asset.action.Actions;
import asset.definition.ActionDefinition;
import entity.Behavior;
import entity.Entity;
import entity.data.EntityPreset;
import entity.data.EntityStats;
import entity.sofia.SofiaStats;

public class Enemy extends Entity {
    public Enemy(String name, EntityPreset preset, Behavior behavior) {
        super(name, preset, behavior, new EntityStats(preset));
    }
    @Override
    public ActionDefinition selectAction() throws IOException {
        List<ActionDefinition> hand = new ArrayList<>(List.of(
                Actions.COMMON_ATTACK
            ));
        int selectedIdx = getBehavior().selectAction(hand);
        if(selectedIdx < 0) {
            return null;
        }
        return hand.get(selectedIdx);
    }
}