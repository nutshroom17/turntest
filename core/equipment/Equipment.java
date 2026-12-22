package equipment;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import action.Action;
import action.Actions;
import entity.stats.BonusStats;

import card.Socket;
public class Equipment {
    // 查询确信stats也能表示初始属性
    public enum EquipmentSlot {
        WEAPON,
        HEAD
    }
    public record EquipmentDefinition(
        String id,
        String name,
        EquipmentSlot slot,
        List<Integer> socketStats,
        BonusStats stats
    ) {
        public EquipmentDefinition {
            if (id == null || id.isBlank()) throw new IllegalArgumentException("Invalid equipment id");
            if (name == null || name.isBlank()) throw new IllegalArgumentException("Invalid equipment name");
            Objects.requireNonNull(slot);
            socketStats = List.copyOf(socketStats);
        }
    }

    private EquipmentDefinition definition;
    private List<Action> cards;
    private List<Socket> sockets;
    public Equipment(EquipmentDefinition definition) {
        this.definition = definition;
        this.sockets = new ArrayList<>();
        this.initSotkets(sockets);
        cards = new ArrayList<>();
    }

    // 初始化插槽
    private void initSotkets(List<Socket> sockets) {
        for(int level : this.definition.socketStats()) {
            Socket socket = new Socket(level);
            this.sockets.add(socket);
        }
    }

    public void insert(Action card, int socketNo) {
        if(card == null) {
            throw new NullPointerException("Invalid card.");
        }
        if(socketNo <= 0 || socketNo > sockets.size()) {
            throw new IllegalArgumentException("No socket here.");
        }
        sockets.get(socketNo - 1).insert(card);
    }

    // public Action remove(String id) {
    //     return remove(Actions.getById(id));
    // }

    public Action remove(int socketNo) {
        if(socketNo <= 0 || socketNo > sockets.size()) {
            throw new IllegalArgumentException("No socket here.");
        }
        Action removed = sockets.get(socketNo - 1).remove();
        if(removed == null) {
            throw new NullPointerException("No card in this socket.");
        }
        return removed;
    }

    public List<Action> removeAll() {
        List<Action> salvage = new ArrayList<>();
        for(Socket socket : sockets) {
            Action removed = socket.remove();
            if(removed != null) {
                salvage.add(removed);
            }
        }
        return List.copyOf(salvage);
    }

    public String getName() {
        return definition.name();
    }

    public EquipmentSlot getSlot() {
        return definition.slot();
    }

    public List<Action> getCards() {
        List<Action> showCards = new ArrayList<>();
        for(Socket socket : sockets) {
            Action showed = socket.remove();
            if(showed == null) {
                showCards.add(Actions.EMPTY);
                continue;
            }
            showCards.add(showed);
        }
        return List.copyOf(showCards);
    }

    public BonusStats getStats() {
        return definition.stats();
    }

} 