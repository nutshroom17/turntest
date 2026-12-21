package equipment;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import action.Action;
import action.Actions;
public class Equipment {
    public enum EquipmentSlot {
        WEAPON,
        HEAD
    }

    public record EquipmentDefinition(
        String id,
        String name,
        EquipmentSlot slot,
        List<Integer> sockets
    ) {
        public EquipmentDefinition {
            if (id == null || id.isBlank()) throw new IllegalArgumentException("Invalid id");
            if (name == null || name.isBlank()) throw new IllegalArgumentException("Invalid name");
            Objects.requireNonNull(slot);
            sockets = List.copyOf(sockets);
        }
    }

    private EquipmentDefinition definition;
    private List<Action> cards;
    public Equipment(EquipmentDefinition definition) {
        this.definition = definition;
        cards = new ArrayList<>();
    }

    public Equipment insert(Action card) {
        if(isSpace()) {
            cards.add(card);
            return this;
        }
        throw new IllegalArgumentException(definition.name() + " has no space to insert.");
    }

    public Action remove(String id) {
        if(cards.isEmpty()) {
            throw new IllegalArgumentException(definition.name() + " has no cards.");
        }
        if(!cards.contains(Actions.getById(id))) {
            throw new IllegalArgumentException(definition.name() + " is not remaining this card.");
        }
        cards.remove(Actions.getById(id));
        return Actions.getById(id);
    }

    public Action remove(Action card) {
        if(cards.isEmpty()) {
            throw new IllegalArgumentException(definition.name() + " has no cards.");
        }
        if(!cards.contains(card)) {
            throw new IllegalArgumentException(definition.name() + " is not remaining this card.");
        }
        cards.remove(card);
        return card;
    }

    public List<Action> removeAll() {
        if(!cards.isEmpty()) {
            throw new IllegalArgumentException(definition.name() + " has no cards.");
        }
        List<Action> salvage = List.copyOf(cards);
        cards.clear();
        return salvage;
    }

    public String getName() {
        return definition.name();
    }

    public EquipmentSlot getSlot() {
        return definition.slot();
    }

    public boolean isSpace() {
        return definition.sockets().size() > cards.size();
    }

    public List<Action> getCards() {
        return List.copyOf(cards);
    }

} 