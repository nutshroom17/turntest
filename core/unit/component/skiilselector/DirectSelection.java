package unit.component.skiilselector;

import asset.definition.ActionDefinition;

public record DirectSelection(
    ActionDefinition skill
) implements SkillSelection {}