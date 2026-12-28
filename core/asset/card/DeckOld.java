package asset.card;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import asset.definition.ActionDefinition;


public class DeckOld {
    private final List<ActionDefinition> cards;
    private List<ActionDefinition> drawPile;
    private List<ActionDefinition> discard;
    private List<ActionDefinition> hands;
    public DeckOld() {
        this.cards = new ArrayList<>();
        // 旧卡组系统
        initDrawPile();
        this.discard =  new ArrayList<>();
        hands = new ArrayList<>();
    }

    /**
     *********************************
     * 
     *    旧API
     * 
     *********************************
     */

    public List<ActionDefinition> buildDrawPile(List<ActionDefinition> cards) {
        if(cards.isEmpty()) {
            drawPile.addAll(cards);
        }
        return cards;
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