package console;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

import action.ActionPhase;
import combat.CombatPhase;

public class ConsoleInput {
    BufferedReader reader;
    private String name;
    private Map<String, String> types;
    private Map<String, String> actions;
    public ConsoleInput(String name) {
        reader = new BufferedReader(new InputStreamReader(System.in));
        this.name = name;
        this.types = getTypeList();
        this.actions = getActionList();
    }

    public Map<String, String> getActionList() {
        Map<String, String> list = new HashMap<>();
        // enum.values() 可以取所有值
        for (ActionPhase phase : ActionPhase.values()) {
            list.put(phase.getText(), phase.name());
        }
        return list;
    }

    public Map<String, String> getTypeList() {
        Map<String, String> list = new HashMap<>();
        for (CombatPhase phase : CombatPhase.values()) {
            list.put(phase.getText(), phase.name());
        }
        return list;
    }

    public void printTypeList() {
        System.out.println("===============");
        System.out.println("[?] chose action type for " + name);
        this.types.forEach((key, value) -> {
            System.out.println(" > " + key + ") " + value);
        });
        System.out.println("===============");
    }

    public void printActionList() {
        System.out.println("===============");
        System.out.println("[?] chose action for " + name);
        this.actions.forEach((key, value) -> {
            System.out.println(" > " + key + ") " + value);
        });
        System.out.println("===============");
    }

    public BufferedReader input() {
            return this.reader;
    }

    public CombatPhase chooseType(String input) throws InterruptedException {
        if(CombatPhase.getByText(input) == null) {
            System.out.println("===============");
            System.out.println("Invalid combat action.");
            System.out.println("===============");
            Thread.sleep(2000);
            return null;
        } else {
            return CombatPhase.getByText(input);
        }
    }
    public ActionPhase chooseAction(String input) throws InterruptedException {
        
        if(ActionPhase.getByText(input) == null) {
            System.out.println("===============");
            System.out.println("Invalid action.");
            System.out.println("===============");
            Thread.sleep(2000);
            return null;
        } else {
            return ActionPhase.getByText(input);
        }
    }

}