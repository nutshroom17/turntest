package asset.card;

import java.util.ArrayList;
import java.util.List;

import asset.action.Skills;
import asset.definition.SkillDefinition;

public class Decks {
    
    public static final List<SkillDefinition> STANTARD = List.of(
            Skills.COMMON_ATTACK,
            Skills.COMMON_ATTACK,
            Skills.HEAVY_ATTACK,
            Skills.HEALING,
            Skills.GAIN_SHIELD,
            Skills.GAIN_SHIELD,
            Skills.SHIELD_ATTACK,
            Skills.SHIELD_ATTACK,
            Skills.SWEEP,
            Skills.GOD_BLESSING
        );
}