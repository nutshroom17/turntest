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
    private List<Action> cards;
    public Deck() {
        this.cards = new ArrayList<>();
        this.initTest();
    }

    private void initTest() {
        // Action RAILGUN = new Action(
        //     "rail_gun",
        //     "railgun",
        //     new ActionEffect()
        //     .addEffect((e, r) -> 32767, 1, 1, EffectType.DAMAGE, Recipient.TARGET)
        // );
        // this.add(RAILGUN);
        // this.add(RAILGUN);
        // this.add(RAILGUN);
        this.add(Actions.COMMON_ATTACK);
        // this.add(Actions.COMMON_ATTACK);
        // this.add(Actions.COMMON_ATTACK);
        // this.add(Actions.HEAVY_ATTACK);
        // this.add(Actions.HEALING);
        // this.add(Actions.HEALING);
        // this.add(Actions.HEALING);
        // this.add(Actions.GAIN_SHIELD);
        // this.add(Actions.GAIN_SHIELD);
        this.add(Actions.GAIN_SHIELD);
        // this.add(Actions.GOD_BLESSING);
        // this.add(Actions.GOD_BLESSING);
        this.add(Actions.SHIELD_ATTACK);
        // this.add(Actions.SHIELD_ATTACK);
        // this.add(Actions.SHIELD_ATTACK);
        // this.add(Actions.SHIELD_IMPACT);
    }

    public int size() {
        return cards.size();
    }

    public void add(Action action) {
        this.cards.add(action);
    }

    public List<Action> getCards() {
        return List.copyOf(cards);
    }

    public List<Action> draw(int size) {
        if(size <= 0 || size > cards.size()) {
            throw new IllegalArgumentException("Invalid hand size.");
        }
        List<Action> pool = new ArrayList<>(this.cards);
        Collections.shuffle(pool);
        List<Action> hands = pool.subList(0, size);

        return List.copyOf(hands);
    }
}