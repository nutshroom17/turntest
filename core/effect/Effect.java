package effect;

import java.util.ArrayList;
import java.util.List;

public class Effect implements EffectInfo {
    public enum Recipient {
        ACTOR,
        TARGET
    }
    public enum EffectType {
        DAMAGE,
        HEALING,
        SHIELD_UP,
        ATK_UP,
        EQUIPMENT
    }
    private List<EffectDefinition> effects;

    public Effect() {
        this.effects = new ArrayList<>();
    }

    public Effect addEffect(EffectCalculator calculator, int range, int times, EffectType effectType, Recipient recipient) {
        effects.add(new EffectDefinition(calculator, range, times, effectType, recipient));
        return this;
    }

    @Override
    public List<EffectDefinition> getEffects() {
        return List.copyOf(this.effects);
    };
}

