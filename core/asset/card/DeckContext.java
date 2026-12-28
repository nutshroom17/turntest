package asset.card;

import asset.definition.ActionDefinition;

public record DeckContext(
    CardZone from,
    CardZone to,
    ActionDefinition card
) {
    public DeckContext {
        if(from == null || to == null || card == null) {
            throw new IllegalArgumentException("Invalid deck context.");
        }
    }

}