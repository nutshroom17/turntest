package unit;

import java.util.List;

public interface UnitComponent {
    
    default List<? extends UnitContext> onBattleStart() {
        return List.of();
    };

    default List<? extends UnitContext> onTurnStart() {
        return List.of();
    };

    default List<? extends UnitContext> onTurnEnd() {
        return List.of();
    };

    default List<? extends UnitContext> onBattleEnd() {
        return List.of();
    };

    default int priority() {
        return 100;
    }
}