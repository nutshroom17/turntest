package asset.card;

import java.util.ArrayList;
import java.util.List;

import asset.definition.ActionDefinition;

public class DeckRule {
    
    public static final DeckOperation DRAW_ONE = deck -> List.of(
        deck.move(
            CardZone.DRAW_PILE,
            CardZone.HAND,
            0
        )
    );
    public static final DeckOperation DISCARD_FIRST = deck -> List.of(
        deck.move(
            CardZone.HAND,
            CardZone.DISCARD,
            0
        )
    );

    public List<ActionDefinition> test(Deck deck) {
        return DRAW_ONE.andThen(DISCARD_FIRST).execute(deck);
    }

    public List<ActionDefinition> drawtest(Deck deck, int cnt) {
        DeckOperation draw = DRAW_ONE;
        for(int i = 1; i < cnt; i++) {
            draw = draw.andThen(DRAW_ONE);
        }
        return draw.execute(deck);
    }
}