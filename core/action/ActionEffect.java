package action;

import java.util.ArrayList;
import java.util.List;

public class ActionEffect implements ActionEffectInfo {
    public enum Recipient {
        ACTOR,
        TARGET
    }
    public enum EffectType {
        DAMAGE,
        HEALING
    }
    private List<Effect> effects;

    public ActionEffect() {
        this.effects = new ArrayList<>();
    }

    public ActionEffect addEffect(int amount, int range, EffectType effectType, Recipient recipient) {
        if(amount < 0) {
            throw new IllegalArgumentException("Invalid effect amount.");
        }
        if(range <= 0) {
            throw new IllegalArgumentException("Invalid effect range.");
        }
        effects.add(new Effect(amount, range, effectType, recipient));
        return this;
    }

    @Override
    public List<Effect> getEffects() {
        return this.effects;
    };
}

