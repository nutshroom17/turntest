
package unit.component.intent;

import unit.UnitContext;

public sealed interface SkillIntent extends UnitContext 
    permits CardIntent, DirectIntent, EndTurnIntent{

}