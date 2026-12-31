package asset.card;

import asset.definition.SkillDefinition;
import unit.UnitContext;

public record DeckContext(
    CardZone from,
    CardZone to,
    SkillDefinition card
) implements UnitContext {
    public DeckContext {
        if(from == null || to == null || card == null) {
            throw new IllegalArgumentException("Invalid deck context.");
        }
    }

}