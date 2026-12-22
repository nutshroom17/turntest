package asset.card;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import asset.action.Actions;
import asset.definition.ActionDefinition;
import effect.Effect;
import effect.Effect.EffectType;
import effect.Effect.Recipient;

public class Deck {
    private final List<ActionDefinition> cards;
    private List<ActionDefinition> drawPile;
    public Deck() {
        this.cards = new ArrayList<>();
        buildDrawPile();
    }

    public void buildDrawPile() {
        drawPile = new ArrayList<>(cards);
        Collections.shuffle(drawPile);
    }

    public int size() {
        return cards.size();
    }

    public void add(ActionDefinition action) {
        cards.add(action);
        drawPile.add(action);
    }

    public void remove(ActionDefinition action) {
        cards.remove(action);
        // drawPile.remove(action);
    }

    public List<ActionDefinition> getCards() {
        return List.copyOf(cards);
    }

    public List<ActionDefinition> draw(int size) {
        if(size <= 0) {
            throw new IllegalArgumentException("Invalid hand size.");
        }
        List<ActionDefinition> hands = new ArrayList<>();
        
        while(hands.size() < size) {
            if(drawPile.isEmpty()) {
                buildDrawPile();
                if(drawPile.isEmpty()) break;
            }
            int drawnSize = Math.min(size - hands.size(), drawPile.size());
            List<ActionDefinition> drawn = this.drawPile.subList(0, drawnSize);
            hands.addAll(drawn);
            drawn.clear();
        }

        return List.copyOf(hands);
    }
}