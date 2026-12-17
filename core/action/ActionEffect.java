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
    private String id;
    private String name;

    public ActionEffect(String id, String name) {
        if(id == null || name == null) {
            throw new IllegalArgumentException("Invalid action: " + id);
        }
        this.effects = new ArrayList<>();
        this.id = id;
        this.name = name;
    }

    public ActionEffect setEffect(int damage, EffectType effectType, Recipient recipient) {
        effects.add(new Effect(damage, effectType, recipient));
        return this;
    }

    @Override
    public String getId() {
        return id;
    }
    @Override
    public String getName() {
        return name;
    }
    @Override
    public List<Effect> getEffects() {
        return this.effects;
    };
}

