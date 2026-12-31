package unit.component.combatbehavior;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.List;

import asset.definition.SkillDefinition;
import console.ConsoleInput;
import unit.Unit;
import unit.UnitComponent;
import unit.UnitContext;
import unit.UnitPreset;
import unit.component.intent.IntentProvider;
import unit.component.intent.SkillIntent;

public class CombatBehavior implements UnitComponent {
    private final IntentProvider provider;
    private int count;

    public List<? extends UnitContext> onTurnStart() {
        count = 0;
        return List.of();
    };

    public List<? extends UnitContext> onTurnEnd() {
        return List.of();
    };

    public CombatBehavior(IntentProvider provider) {
        this.provider = provider;
    }

    public SkillIntent selectSkill(Unit actor) {
        SkillIntent intent = provider.decide(actor, count);
        count++;
        return intent;
    }
}