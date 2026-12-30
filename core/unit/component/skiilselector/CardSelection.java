package unit.component.skiilselector;

import asset.definition.ActionDefinition;

public record CardSelection(
    ActionDefinition skill,
    int index
) implements SkillSelection {}