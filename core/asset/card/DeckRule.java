package asset.card;

import java.util.ArrayList;
import java.util.List;

import asset.definition.ActionDefinition;

public class DeckRule {
    
    public static final DeckOperation DRAW_ONE = deck ->
        deck.move(
            CardZone.DRAW_PILE,
            CardZone.HAND,
            0
        );
    public static final DeckOperation DISCARD_FIRST = deck ->
        deck.move(
            CardZone.HAND,
            CardZone.DISCARD,
            0
        );
    public static final DeckOperation DISCARD_ALL = deck ->
        deck.moveAll(
            CardZone.HAND,
            CardZone.DISCARD
        );
    public static final DeckOperation DISCARD_FINAL = deck ->
        deck.moveRange(
            CardZone.HAND,
            CardZone.DISCARD,
            deck.getHandSize() - 1,
            1
        );

    public List<ActionDefinition> test(Deck deck) {
        return DRAW_ONE.andThen(DISCARD_FIRST).execute(deck);
    }

    public static final DeckOperation DRAW_THREE = DeckRule.DRAW_ONE.repeat(3);

    public static final DeckOperation testopre = DeckRule.DRAW_ONE.repeat(3).andThen(DeckRule.DISCARD_FIRST).repeat(2);
}