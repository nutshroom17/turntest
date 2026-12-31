package unit.component.intent;

import asset.definition.SkillDefinition;

public record CardIntent(
    SkillDefinition skill,
    int index
) implements SkillIntent {}