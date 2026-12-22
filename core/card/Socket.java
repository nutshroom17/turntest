package card;

import action.Action;
import action.Actions;

public class Socket {
    private final int level;
    private Action card;

    public Socket(int level) {
        this.level = level;
    }

    public boolean insert(Action card) {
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

    public Action remove() {
        Action removed = this.card;
        this.card = null;
        return removed;
    }

    public int getLevel() {
        return level;
    }
    public Action getCard() {
        return card;
    }
    public boolean isEmpty() {
        return card == null;
    }
}