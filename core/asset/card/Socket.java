package asset.card;

import asset.action.Skills;
import asset.definition.SkillDefinition;

public class Socket {
    private final int level;
    private SkillDefinition card;

    public Socket(int level) {
        this.level = level;
    }

    public boolean insert(SkillDefinition card) {
        if(card == null) {
            throw new NullPointerException("Invalid card for socket.");
        }
        if(card.level() > level) {
            System.out.println("Socket level not enough: lv." + level + " < " + card.name() + " lv." + card.level());
            return false;
        }
        if(!isEmpty()) {
            System.out.println("This socket has no space to insert.");
            return false;
        }
        this.card = card;
        return true;
    }

    public SkillDefinition remove() {
        SkillDefinition removed = this.card;
        this.card = null;
        return removed;
    }

    public int getLevel() {
        return level;
    }
    public SkillDefinition getCard() {
        return card;
    }
    public boolean isEmpty() {
        return card == null;
    }
}