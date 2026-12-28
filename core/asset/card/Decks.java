package asset.card;

import java.util.ArrayList;
import java.util.List;

import asset.action.Actions;
import asset.definition.ActionDefinition;

public class Decks {
    
    public static final List<ActionDefinition> STANTARD = List.of(
            Actions.COMMON_ATTACK,
            Actions.COMMON_ATTACK,
            Actions.HEAVY_ATTACK,
            Actions.HEALING,
            Actions.GAIN_SHIELD,
            Actions.GAIN_SHIELD,
            Actions.SHIELD_ATTACK,
            Actions.SHIELD_ATTACK,
            Actions.SWEEP,
            Actions.GOD_BLESSING
        );
}