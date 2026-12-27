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
    private List<ActionDefinition> hands;
    public Deck() {
        this.cards = new ArrayList<>();
        buildDrawPile();
    }

    public void buildDrawPile() {
        drawPile = new ArrayList<>(cards);
        hands = new ArrayList<>();
        Collections.shuffle(drawPile);
    }

    public void clearHands() {
        hands.clear();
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
        List<ActionDefinition> addhands = new ArrayList<>();
        
        while(addhands.size() < size) {
            if(drawPile.isEmpty()) {
                buildDrawPile();
                if(drawPile.isEmpty()) break;
            }
            int drawnSize = Math.min(size - addhands.size(), drawPile.size());
            List<ActionDefinition> drawn = this.drawPile.subList(0, drawnSize);
            addhands.addAll(drawn);
            drawn.clear();
        }
        hands.addAll(addhands);
        return List.copyOf(hands);
    }
    
    public ActionDefinition use(ActionDefinition card) {
        hands.remove(card);
        return card;
    }
    public List<ActionDefinition> getHands() {
        return List.copyOf(hands);
    }
}