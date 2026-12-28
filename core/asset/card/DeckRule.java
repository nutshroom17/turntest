package asset.card;

import java.util.ArrayList;
import java.util.List;

import asset.definition.ActionDefinition;

/**
 * 
 * > RECYCLE <br>
 *  <br>
 * > DRAW_ONE <br>
 * > DRAW(count) <br>
 * 
 * > DISCARD_FIRST <br>
 * > DISCARD(count) <br>
 * > DISCARD_ALL <br>
 *  <br>
 * > DISCARD_FINAL <br>
 * > DISCARD_LAST(count) <br>
 * > DISCARD_DRAW_PILE(count) <br>
 * > DISCARD_AT(start, count) <br>
 *  <br>
 * > ADD_TO_HAND(Card) <br>
 * 
 */
public class DeckRule {
    public static final CardZone DRAW_PILE = CardZone.DRAW_PILE;
    public static final CardZone HAND = CardZone.HAND;
    public static final CardZone DISCARD = CardZone.DISCARD;

    public static final DeckOperation RESHUFFLE = deck -> {
        deck.reshuffle(DRAW_PILE);
        return List.of();
    };

    public static final DeckOperation RECYCLE = deck -> {
        List<DeckContext> result = 
        deck.moveAll(
            DISCARD,
            DRAW_PILE
        );
        deck.reshuffle(DRAW_PILE);
        return List.copyOf(result);
    };

    public static final DeckOperation DRAW_ONE = DRAW(1);

    public static final DeckOperation DRAW(int count) {
        if(count < 0) {
            throw new IllegalArgumentException("Invalid draw count.");
        }
        return deck -> {
            List<DeckContext> result = new ArrayList<>();
            int drawCount = count;
            int drawn = 0;
            while(drawCount > 0) {
                if(deck.isEmpty(DRAW_PILE)) {
                    result.addAll(RECYCLE.execute(deck));
                }
                if(deck.isEmpty(DRAW_PILE)) {
                    break;
                }
                drawn = Math.min(drawCount, deck.getSize(DRAW_PILE));
                drawCount -= drawn;
                result.addAll(
                    deck.moveRange(
                        DRAW_PILE,
                        HAND,
                        0,
                        drawn
                    )
                );
            }
            return List.copyOf(result);
        };
    }

    public static final DeckOperation DISCARD_FIRST = DISCARD_AT(0,1);

    public static final DeckOperation DISCARD(int count) { return DISCARD_AT(0,count); }

    public static final DeckOperation DISCARD_ALL = deck ->
        deck.moveAll(
            HAND,
            DISCARD
        );
    
    public static final DeckOperation DISCARD_FINAL = DISCARD_LAST(1);
    
    public static final DeckOperation DISCARD_LAST(int count) {
        if(count < 0) {
            throw new IllegalArgumentException("Invalid discard count.");
        }
        return deck ->
            deck.moveRange(
                HAND,
                DISCARD,
                deck.getSize(HAND) - count,
                count
            );
    }
    
    public static final DeckOperation DISCARD_DRAW_PILE(int count) {
        if(count < 0) {
            throw new IllegalArgumentException("Invalid discard count.");
        }
        return deck -> deck.moveRange(
            DRAW_PILE,
            DISCARD,
            0,
            count
        );
    }

    public static final DeckOperation DISCARD_AT(int start, int count) {
        if(count < 0) {
            throw new IllegalArgumentException("Invalid discard count.");
        }
        return deck -> deck.moveRange(
            HAND,
            DISCARD,
            start,
            count
        );
    }

    public static final DeckOperation ADD_TO_HAND(ActionDefinition card) {
        return deck -> deck.addCard(
            HAND,
            card
        );
    }

    public static final DeckOperation ADD_TO_HAND(List<ActionDefinition> cards) {
        return deck -> deck.addCard(
            DRAW_PILE,
            cards
        );
    }

    public static final DeckOperation ADD_TO_DRAW_PILE(ActionDefinition card) {
        return deck -> deck.addCard(
            DRAW_PILE,
            card
        );
    }

    public static final DeckOperation ADD_TO_DRAW_PILE(List<ActionDefinition> cards) {
        return deck -> deck.addCard(
            DRAW_PILE,
            cards
        );
    }

    public List<DeckContext> test(Deck deck) {
        return DISCARD_AT(deck.getSize(HAND) - 1, 1).andThen(DRAW_ONE).execute(deck);
    }

    public static final DeckOperation testopre = DeckRule.DRAW_ONE.repeat(3).andThen(DeckRule.DISCARD_FIRST).repeat(2);

    public static final List<DeckContext> execute(DeckOperation operation, Deck deck) {
        return operation.execute(deck);
    }
}