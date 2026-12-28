package asset.equipment;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import asset.action.Actions;
import asset.card.Deck;
import asset.card.DeckOld;
import asset.card.Socket;
import asset.definition.ActionDefinition;
import entity.sofia.BonusStats;
import asset.definition.EquipmentDefinition;
import asset.inventory.InventoryEntry;
import effect.EffectInfo;

public class Equipment implements InventoryEntry {
    // 查询确信stats也能表示初始属性
    public enum EquipmentSlot {
        WEAPON,
        HEAD
    }

    private final EquipmentDefinition definition;
    private final List<Socket> sockets;
    private Deck boundDeck;
    public Equipment(EquipmentDefinition definition) {
        this.definition = definition;
        this.sockets = new ArrayList<>();
        this.initSotkets();
    }

    // 初始化插槽
    private void initSotkets() {
        for(int level : this.definition.socketStats()) {
            Socket socket = new Socket(level);
            this.sockets.add(socket);
        }
    }

    // 绑定卡组
    public void bindDeck(Deck boundDeck) {
        this.boundDeck = boundDeck;
        // addCardTo(boundDeck);
    }

    // 解绑卡组
    public void unbindDeck() {
        if (boundDeck == null) return;

        // removeCardFrom(boundDeck);
        boundDeck = null;
    }

    public boolean insert(ActionDefinition card, int socketNo) {
        if(card == null) {
            throw new NullPointerException("Invalid card.");
        }
        if(socketNo <= 0 || socketNo > sockets.size()) {
            throw new IllegalArgumentException("No socket here.");
        }
        boolean inserted = sockets.get(socketNo - 1).insert(card);
        // // 若绑定卡组，则随时适配
        // if(inserted && this.boundDeck != null) {
        //     this.boundDeck.addCard(card);
        // }
        return inserted;
    }

    // public Action remove(String id) {
    //     return remove(Actions.getById(id));
    // }

    public ActionDefinition remove(int socketNo) {
        if(socketNo <= 0 || socketNo > sockets.size()) {
            throw new IllegalArgumentException("No socket here.");
        }
        ActionDefinition removed = sockets.get(socketNo - 1).remove();
        if(removed == null) {
            throw new NullPointerException("No card in this socket.");
        }
        // // 若绑定卡组，则随时适配
        // if(this.boundDeck != null) {
        //     this.boundDeck.removeCard(removed);
        // }
        return removed;
    }

    public List<ActionDefinition> removeAll() {
        List<ActionDefinition> salvage = new ArrayList<>();
         for (int i = 0; i < sockets.size(); i++) {
            if(!sockets.get(i).isEmpty()) {
                // 复用remove逻辑
                salvage.add(remove(i + 1));
            }
        }
        return List.copyOf(salvage);
    }
    @Override
    public String getId() {
        return definition.id();
    }
    @Override
    public String getName() {
        return definition.name();
    }
    @Override
    public int getQuantity() {
        return 1;
    }

    public EquipmentSlot getSlot() {
        return definition.slot();
    }

    public List<ActionDefinition> getCards() {
        List<ActionDefinition> cards = new ArrayList<>();
        for(Socket socket : sockets) {
            if (!socket.isEmpty()) {
                cards.add(socket.getCard());
            }
        }
        return List.copyOf(cards);
    }

    // public void addCardTo(DeckOld deck) {
    //     for(ActionDefinition card : getCards()) {
    //         deck.addCard(card);
    //     }
    // }

    // public void removeCardFrom(DeckOld deck) {
    //     for(ActionDefinition card : getCards()) {
    //         deck.removeCard(card);
    //     }
    // }

    public BonusStats getStats() {
        return definition.stats();
    }

    public EffectInfo getEffect() {
        return definition.equipmenEffect();
    }
} 