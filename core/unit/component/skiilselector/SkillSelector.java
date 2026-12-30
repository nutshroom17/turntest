package unit.component.skiilselector;

import asset.definition.ActionDefinition;
import unit.Unit;

@FunctionalInterface
public interface SkillSelector {
    SkillSelection select(Unit unit);
}