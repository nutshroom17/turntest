package asset.card;

import java.util.ArrayList;
import java.util.List;

import asset.definition.ActionDefinition;

@FunctionalInterface
public interface DeckOperation {
    List<ActionDefinition> execute(Deck deck);
    default DeckOperation andThen(DeckOperation next) {
        return deck -> {
            List<ActionDefinition> moved = new ArrayList<>();
            moved.addAll(this.execute(deck));
            moved.addAll(next.execute(deck));
            return List.copyOf(moved);
        };
    }
}