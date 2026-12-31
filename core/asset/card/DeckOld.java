package asset.card;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import asset.definition.SkillDefinition;


public class DeckOld {
    private final List<SkillDefinition> cards;
    private List<SkillDefinition> drawPile;
    private List<SkillDefinition> discard;
    private List<SkillDefinition> hands;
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

    public List<SkillDefinition> buildDrawPile(List<SkillDefinition> cards) {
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
    public List<SkillDefinition> initDiscard() {
        List<SkillDefinition> currentDiscard = List.copyOf(discard);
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
    public void addCard(SkillDefinition action) {
        cards.add(action);
    }

    // 卡组移除
    public void removeCard(SkillDefinition action) {
        cards.remove(action);
    }

    // 牌山添加
    public void addToDrawPile(SkillDefinition action) {
        drawPile.add(action);
    }

    // 牌山移除
    public void removeFromDrawPile(SkillDefinition action) {
        drawPile.remove(action);
    }

    // 牌山添加
    public void addToDiscard(SkillDefinition action) {
        discard.add(action);
    }

    // 牌山移除
    public void removeFromDiscard(SkillDefinition action) {
        discard.remove(action);
    }

    // 获取牌堆信息
    public List<SkillDefinition> getDrawPile() {
        return List.copyOf(drawPile);
    }

    // 抽取手牌
    public List<SkillDefinition> draw(int size) {
        if(size <= 0) {
            throw new IllegalArgumentException("Invalid hand size.");
        }
        List<SkillDefinition> addhands = new ArrayList<>();

        while(addhands.size() < size) {
            if(drawPile.isEmpty()) {
                initDrawPile();
                if(drawPile.isEmpty()) break;
            }
            int drawnSize = Math.min(size - addhands.size(), drawPile.size());
            List<SkillDefinition> drawn = this.drawPile.subList(0, drawnSize);
            addhands.addAll(drawn);
            drawn.clear();
        }
        hands.addAll(addhands);
        return List.copyOf(hands);
    }

    public SkillDefinition use(SkillDefinition card) {
        hands.remove(card);
        return card;
    }

    public List<SkillDefinition> getHands() {
        return List.copyOf(hands);
    }
}