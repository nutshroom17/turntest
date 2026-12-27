package asset.card;

import java.util.ArrayList;
import java.util.List;

import asset.definition.ActionDefinition;

@FunctionalInterface
public interface DeckOperation {
    List<ActionDefinition> execute(Deck deck);
    default DeckOperation andThen(DeckOperation next) {
        return deck -> {
            List<ActionDefinition> result = new ArrayList<>();
            result.addAll(this.execute(deck));
            result.addAll(next.execute(deck));
            return List.copyOf(result);
        };
    }
    default DeckOperation repeat(int count) {
        if(count < 0) {
            throw new IllegalArgumentException("Invalid operation times.");
        }
        return deck -> {
            List<ActionDefinition> result = new ArrayList<>();
            for(int i = 0; i < count; i++) {
                result.addAll(this.execute(deck));
            }
            return List.copyOf(result);
        };
    }
}