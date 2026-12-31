package unit.component.intent;

import asset.definition.SkillDefinition;
import unit.Unit;

@FunctionalInterface
public interface IntentProvider {
    SkillIntent decide(Unit unit, int count);
}