package behavior;

import console.ConsoleInput;
import console.CombatOption;
import action.Action;

import java.io.IOException;

public class PlayerBehavior implements Behavior {
    ConsoleInput input;
    public PlayerBehavior() {
        input = new ConsoleInput();
    }
    @Override
    public void setName(String name) {
        input.setName(name);
    }

    @Override
    public CombatOption selectCombatOption() {
        try{
            return input.selectCombatOption();
        } catch(IOException e) {
            // 运行时异常，不需要强制声明throw
            throw new RuntimeException(e);
        }
    };
    @Override
    public Action selectAction() {
        try{
            return input.selectAction();
        } catch(IOException e) {
            throw new RuntimeException(e);
        }
    };
}