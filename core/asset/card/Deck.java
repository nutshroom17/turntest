package asset.card;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

import asset.definition.SkillDefinition;

/**
 * 
 * > initalize(List<Card>)
 * > move(from, to, index)
 * > moveRange(from, to, start, count)
 * > moveAll(from, to)
 * > addCard(zone, Card)
 * > getSize(zone)
 * > isEmpty(zone)
 * > reshuffle(zone)
 * > dispose()
 * > execute(DeckRule)
 * > executeAtomically(DeckRule)
 */
public class Deck {
    private Map<CardZone, List<SkillDefinition>> decks = new EnumMap<>(CardZone.class);
    public Deck() {
    }

    // copy of
    public Deck(Map<CardZone, List<SkillDefinition>> source) {
        source.forEach((zone, cards) -> {
            this.decks.put(zone, new ArrayList<>(cards));
        });
    }

    public void initialize(List<SkillDefinition> cards) {
        decks.put(CardZone.DRAW_PILE, new ArrayList<>(cards));
        decks.put(CardZone.HAND, new ArrayList<>());
        decks.put(CardZone.DISCARD, new ArrayList<>());
    }

    public List<SkillDefinition> preview(CardZone zone) {
        return List.copyOf(this.decks.get(zone));
    }

    public SkillDefinition preview(CardZone zone, int index) {
        return this.decks.get(zone).get(index);
    }

    public List<DeckContext> move(CardZone from, CardZone to, int index) {
        List<SkillDefinition> fromZone = decks.get(from);
        List<SkillDefinition> toZone = decks.get(to);
        if(fromZone == null || toZone == null) {
            throw new IllegalArgumentException("Invalid cardzone.");
        }
        if(index < 0 || index >= decks.get(from).size()) {
            throw new IllegalArgumentException("Invalid index.");
        }
        List<SkillDefinition> moved = new ArrayList<>();
        moved.add(fromZone.remove(index));
        if (!moved.isEmpty()) {
            toZone.addAll(moved);
            
        }
        return collectContext(from, to, moved);
    }

    public List<DeckContext> moveRange(CardZone from, CardZone to, int start, int count) {
        List<SkillDefinition> fromZone = decks.get(from);
        List<SkillDefinition> toZone = decks.get(to);
        if(fromZone == null || toZone == null) {
            throw new IllegalArgumentException("Invalid cardzone.");
        }
        if(start < 0 || start > decks.get(from).size()) {
            throw new IllegalArgumentException("Invalid start index.");
        }
        if(count < 0 || count + start > decks.get(from).size()) {
            throw new IllegalArgumentException("Invalid opration.");
        }
        List<SkillDefinition> moved = new ArrayList<>();
        for(int i = 0; i < count; i++) {
            moved.add(fromZone.remove(start));
        }
        if (!moved.isEmpty()) {
            toZone.addAll(moved);
        }
        return collectContext(from, to, moved);
    }

    public List<DeckContext> moveAll(CardZone from, CardZone to) {
        List<SkillDefinition> fromZone = decks.get(from);
        List<SkillDefinition> toZone = decks.get(to);
        if(fromZone == null || toZone == null) {
            throw new IllegalArgumentException("Invalid cardzone.");
        }
        List<SkillDefinition> moved = new ArrayList<>(fromZone);
        fromZone.clear();
        if(!moved.isEmpty()) {
            toZone.addAll(moved);
        }
        return collectContext(from, to, moved);
    }

    public List<DeckContext> addCard(CardZone zone, SkillDefinition card) {
        if(card == null) {
            throw new IllegalArgumentException("Invalid card.");
        }
        decks.get(zone).add(card);

        return List.of(new DeckContext(
                CardZone.OUTSIDE,
                zone,
                card
            ));
    }

    public List<DeckContext> addCard(CardZone zone, List<SkillDefinition> cards) {
        if(cards.isEmpty()) {
            return collectContext(CardZone.OUTSIDE, zone, cards);
        }
        for(SkillDefinition card : cards) {
            addCard(zone, card);
        }
        return collectContext(CardZone.OUTSIDE, zone, cards);
    }
    // public List<ActionDefinition> removeCard(CardZone zone, ActionDefinition card) {
    //     if(card == null) {
    //         throw new IllegalArgumentException("Invalid card.");
    //     }
    //     decks.get(zone).remove(card);
    //     return List.of(card);
    // }

    public int getSize(CardZone zone) {
        return decks.get(zone).size();
    }

    public boolean isEmpty(CardZone zone) {
        return decks.get(zone).isEmpty();
    }

    public void reshuffle(CardZone zone) {
        Collections.shuffle(decks.get(zone));
    }

    public List<SkillDefinition> dispose() {
        List<SkillDefinition> result = new ArrayList<>();
        result.addAll(decks.get(CardZone.DRAW_PILE));
        result.addAll(decks.get(CardZone.HAND));
        result.addAll(decks.get(CardZone.DISCARD));
        decks.get(CardZone.DRAW_PILE).clear();
        decks.get(CardZone.HAND).clear();
        decks.get(CardZone.DISCARD).clear();
        return List.copyOf(result);
    }

    public List<DeckContext> execute(DeckOperation operation) {
        return DeckRule.execute(operation, this);
    }

    public List<DeckContext> executeAtomically(DeckOperation operation) {
        Deck copy = new Deck(decks);
        List<DeckContext> result = DeckRule.execute(operation, copy);
        this.decks = copy.decks;
        return result;
    }

    private List<DeckContext> collectContext(CardZone from, CardZone to, List<SkillDefinition> cards) {
        List<DeckContext> contexts = new ArrayList<>();
        for(SkillDefinition card : cards) {
            contexts.add(new DeckContext(
                from,
                to,
                card
            ));
        }
        return List.copyOf(contexts);
    } 
}