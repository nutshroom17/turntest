package equipment;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import action.Action;
import action.Actions;
public class Equipment {
    // 查询确信stats也能表示初始属性
    public record BonusStats(
        int bonusHP,
        int bonusATK,
        int bonusSHD
    ) {
        public static final BonusStats EMPTY = new BonusStats(0, 0, 0);
        public BonusStats {
            if (bonusSHD < 0) throw new IllegalArgumentException("Invalid equipment stats");
        }
    }
    public enum EquipmentSlot {
        WEAPON,
        HEAD
    }

    
    public record EquipmentDefinition(
        String id,
        String name,
        EquipmentSlot slot,
        List<Integer> sockets,
        BonusStats stats
    ) {
        public EquipmentDefinition {
            if (id == null || id.isBlank()) throw new IllegalArgumentException("Invalid equipment id");
            if (name == null || name.isBlank()) throw new IllegalArgumentException("Invalid equipment name");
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

    public void insert(Action card) {
        if(card == null) {
            throw new NullPointerException("Invalid card.");
        }
        if(!isSpace()) {
            throw new IllegalStateException(definition.name() + " has no space to insert.");
        }
        cards.add(card);
    }

    public Action remove(String id) {
        return remove(Actions.getById(id));
    }

    public Action remove(Action card) {
        if(cards.isEmpty()) {
            throw new IllegalArgumentException(definition.name() + " has no cards.");
        }
        cards.remove(card);
        return card;
    }

    public List<Action> removeAll() {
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

    public BonusStats getStats() {
        return definition.stats();
    }

} 