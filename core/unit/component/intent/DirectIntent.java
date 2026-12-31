package unit.component.intent;

import asset.definition.SkillDefinition;

public record DirectIntent(
    SkillDefinition skill
) implements SkillIntent {}