package unit.component.combatbehavior;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.List;

import asset.definition.ActionDefinition;
import console.ConsoleInput;
import unit.Unit;
import unit.UnitComponent;
import unit.UnitContext;
import unit.UnitPreset;
import unit.component.skiilselector.SkillSelection;
import unit.component.skiilselector.SkillSelector;

public class CombatBehavior implements UnitComponent {
    private final SkillSelector selector;

    public CombatBehavior(SkillSelector selector) {
        this.selector = selector;
    }

    public SkillSelection selectSkill(Unit actor) {
        return selector.select(actor);
    }
}