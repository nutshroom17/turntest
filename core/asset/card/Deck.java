package asset.card;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import asset.definition.ActionDefinition;


public class Deck {
    private final Map<CardZone, List<ActionDefinition>> deck = new EnumMap<>(CardZone.class);
    public Deck() {
    }

    public void initialize(List<ActionDefinition> cards) {
        deck.put(CardZone.DRAW_PILE, new ArrayList<>(cards));
        deck.put(CardZone.HAND, new ArrayList<>());
        deck.put(CardZone.DISCARD, new ArrayList<>());
    }


    public List<ActionDefinition> move(CardZone from, CardZone to, int index) {
        List<ActionDefinition> fromZone = deck.get(from);
        List<ActionDefinition> toZone = deck.get(to);
        if(fromZone == null || toZone == null) {
            throw new IllegalArgumentException("Invalid cardzone.");
        }
        if(index < 0 || index >= deck.get(from).size()) {
            throw new IllegalArgumentException("Invalid index.");
        }
        List<ActionDefinition> moved = new ArrayList<>();
        moved.add(fromZone.remove(index));
        if (!moved.isEmpty()) {
            toZone.addAll(moved);
        }
        return moved;
    }

    public List<ActionDefinition> moveRange(CardZone from, CardZone to, int start, int count) {
        List<ActionDefinition> fromZone = deck.get(from);
        List<ActionDefinition> toZone = deck.get(to);
        if(fromZone == null || toZone == null) {
            throw new IllegalArgumentException("Invalid cardzone.");
        }
        if(start < 0 || start > deck.get(from).size()) {
            throw new IllegalArgumentException("Invalid start index.");
        }
        if(count < 0 || count + start > deck.get(from).size()) {
            throw new IllegalArgumentException("Invalid opration.");
        }
        List<ActionDefinition> moved = new ArrayList<>();
        for(int i = 0; i < count; i++) {
            moved.add(fromZone.remove(start));
        }
        if (!moved.isEmpty()) {
            toZone.addAll(moved);
        }
        return List.copyOf(moved);
    }

    public List<ActionDefinition> moveAll(CardZone from, CardZone to) {
        List<ActionDefinition> fromZone = deck.get(from);
        List<ActionDefinition> toZone = deck.get(to);
        if(fromZone == null || toZone == null) {
            throw new IllegalArgumentException("Invalid cardzone.");
        }
        List<ActionDefinition> moved = new ArrayList<>(fromZone);
        fromZone.clear();
        if(!moved.isEmpty()) {
            toZone.addAll(moved);
        }
        return List.copyOf(moved);
    }

    public List<ActionDefinition> addCard(CardZone zone, ActionDefinition card) {
        if(card == null) {
            throw new IllegalArgumentException("Invalid card.");
        }
        deck.get(zone).add(card);
        return List.of(card);
    }
    // public List<ActionDefinition> removeCard(CardZone zone, ActionDefinition card) {
    //     if(card == null) {
    //         throw new IllegalArgumentException("Invalid card.");
    //     }
    //     deck.get(zone).remove(card);
    //     return List.of(card);
    // }

    public int getSize(CardZone zone) {
        return deck.get(zone).size();
    }

    public boolean isEmpty(CardZone zone) {
        return deck.get(zone).isEmpty();
    }

    public void reshuffle(CardZone zone) {
        Collections.shuffle(deck.get(zone));
    }

    public List<ActionDefinition> dispose() {
        List<ActionDefinition> result = new ArrayList<>();
        result.addAll(deck.get(CardZone.DRAW_PILE));
        result.addAll(deck.get(CardZone.HAND));
        result.addAll(deck.get(CardZone.DISCARD));
        deck.get(CardZone.DRAW_PILE).clear();
        deck.get(CardZone.HAND).clear();
        deck.get(CardZone.DISCARD).clear();
        return List.copyOf(result);
    }

    public List<ActionDefinition> execute(DeckOperation operation) {
        return DeckRule.execute(operation, this);
    }
}