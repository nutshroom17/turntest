package card;

import action.Action;
import action.Actions;

public class Socket {
    private final int level;
    private Action card;

    public Socket(int level) {
        this.level = level;
    }

    public void insert(Action card) {
        if(!isEmpty()) {
            throw new IllegalStateException("This socket has no space to insert.");
        }
        this.card = card;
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