package card;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import action.Action;
import action.ActionEffect;
import action.Actions;
import action.ActionEffect.EffectType;
import action.ActionEffect.Recipient;

public class Deck {
    private final List<Action> cards;
    private List<Action> drawPile;
    public Deck() {
        this.cards = new ArrayList<>();
        buildDrawPile();
        // init();
    }

    // private void init() {
    //     this.add(Actions.COMMON_ATTACK);
    //     this.add(Actions.GAIN_SHIELD);
    //     this.add(Actions.SHIELD_ATTACK);
    // }

    public void buildDrawPile() {
        drawPile = new ArrayList<>(cards);
        Collections.shuffle(drawPile);
    }

    public int size() {
        return cards.size();
    }

    public void add(Action action) {
        cards.add(action);
    }

    public void remove(Action action) {
        cards.remove(action);
        if(drawPile.contains(action)) {
            drawPile.remove(action);
        }
    }

    public List<Action> getCards() {
        return List.copyOf(cards);
    }

    public List<Action> draw(int size) {
        if(size <= 0) {
            throw new IllegalArgumentException("Invalid hand size.");
        }
        List<Action> hands = new ArrayList<>();
        
        while(hands.size() < size) {
            if(drawPile.isEmpty()) {
                buildDrawPile();
                if(drawPile.isEmpty()) break;
            }
            int drawnSize = Math.min(size - hands.size(), drawPile.size());
            List<Action> drawn = this.drawPile.subList(0, drawnSize);
            hands.addAll(drawn);
            drawn.clear();
        }

        return List.copyOf(hands);
    }
}