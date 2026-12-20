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
        HEALING,
        SHIELD_UP
    }
    private List<Effect> effects;

    public ActionEffect() {
        this.effects = new ArrayList<>();
    }

    public ActionEffect addEffect(ActionCalculator calculator, int range, int times, EffectType effectType, Recipient recipient) {
        effects.add(new Effect(calculator, range, times, effectType, recipient));
        return this;
    }

    @Override
    public List<Effect> getEffects() {
        return List.copyOf(this.effects);
    };
}

