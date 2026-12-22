package asset.card;

import asset.action.Actions;
import asset.definition.ActionDefinition;

public class Socket {
    private final int level;
    private ActionDefinition card;

    public Socket(int level) {
        this.level = level;
    }

    public boolean insert(ActionDefinition card) {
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

    public ActionDefinition remove() {
        ActionDefinition removed = this.card;
        this.card = null;
        return removed;
    }

    public int getLevel() {
        return level;
    }
    public ActionDefinition getCard() {
        return card;
    }
    public boolean isEmpty() {
        return card == null;
    }
}