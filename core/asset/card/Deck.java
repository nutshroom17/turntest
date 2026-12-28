package asset.card;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import asset.action.Actions;
import asset.definition.ActionDefinition;
import effect.Effect;
import effect.Effect.EffectType;
import effect.Effect.Recipient;

public class Deck {
    private final Map<CardZone, List<ActionDefinition>> deck = new EnumMap<>(CardZone.class);
    private final List<ActionDefinition> cards;
    private List<ActionDefinition> drawPile;
    private List<ActionDefinition> discard;
    private List<ActionDefinition> hands;
    public Deck() {
        this.cards = new ArrayList<>();
        // 旧卡组系统
        initDrawPile();
        this.discard =  new ArrayList<>();
        hands = new ArrayList<>();

        // 新卡组系统
        initialize(cards);
    }

    public void initialize(List<ActionDefinition> cards) {
        deck.put(CardZone.DRAW_PILE, cards);
        deck.put(CardZone.HAND, new ArrayList<>());
        deck.put(CardZone.DISCARD, new ArrayList<>());
    }

    public List<ActionDefinition> buildDrawPile(List<ActionDefinition> cards) {
        if(cards.isEmpty()) {
            drawPile.addAll(cards);
        }
        return cards;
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

    public List<ActionDefinition> add(CardZone zone, ActionDefinition card) {
        if(card == null) {

        }
        deck.get(zone).add(card);
        return List.of(card);
    }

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

    // 初始化牌山
    public void initDrawPile() {
        drawPile = new ArrayList<>(cards);
        reshuffle();
    }

    // 初始化弃牌堆
    public List<ActionDefinition> initDiscard() {
        List<ActionDefinition> currentDiscard = List.copyOf(discard);
        discard.clear();
        return currentDiscard;
    }

    // 洗牌
    public void reshuffle() {
        Collections.shuffle(drawPile);
    }

    // 清空手牌
    public void clearHands() {
        hands.clear();
    }

    // 卡组添加
    public void addCard(ActionDefinition action) {
        cards.add(action);
    }

    // 卡组移除
    public void removeCard(ActionDefinition action) {
        cards.remove(action);
    }

    // 牌山添加
    public void addToDrawPile(ActionDefinition action) {
        drawPile.add(action);
    }

    // 牌山移除
    public void removeFromDrawPile(ActionDefinition action) {
        drawPile.remove(action);
    }

    // 牌山添加
    public void addToDiscard(ActionDefinition action) {
        discard.add(action);
    }

    // 牌山移除
    public void removeFromDiscard(ActionDefinition action) {
        discard.remove(action);
    }

    // 获取牌堆信息
    public List<ActionDefinition> getDrawPile() {
        return List.copyOf(drawPile);
    }

    // 抽取手牌
    public List<ActionDefinition> draw(int size) {
        if(size <= 0) {
            throw new IllegalArgumentException("Invalid hand size.");
        }
        List<ActionDefinition> addhands = new ArrayList<>();

        while(addhands.size() < size) {
            if(drawPile.isEmpty()) {
                initDrawPile();
                if(drawPile.isEmpty()) break;
            }
            int drawnSize = Math.min(size - addhands.size(), drawPile.size());
            List<ActionDefinition> drawn = this.drawPile.subList(0, drawnSize);
            addhands.addAll(drawn);
            drawn.clear();
        }
        hands.addAll(addhands);
        return List.copyOf(hands);
    }

    public ActionDefinition use(ActionDefinition card) {
        hands.remove(card);
        return card;
    }

    public List<ActionDefinition> getHands() {
        return List.copyOf(hands);
    }
}