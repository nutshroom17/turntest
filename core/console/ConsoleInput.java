package console;

import java.io.BufferedReader;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

import action.Action;

public class ConsoleInput {
    BufferedReader reader;
    private String name;
    private Map<String, String> options;
    private Map<String, String> actions;
    public ConsoleInput(String name) {
        reader = new BufferedReader(new InputStreamReader(System.in));
        this.name = name;
        this.options = getCombatOptions();
        this.actions = getActionList();
    }

    public Map<String, String> getActionList() {
        Map<String, String> list = new HashMap<>();
        // enum.values() 可以取所有值
        for (ActionOption phase : ActionOption.values()) {
            list.put(phase.getId(), phase.getAction().getName());
        }
        return list;
    }

    public Map<String, String> getCombatOptions() {
        Map<String, String> list = new HashMap<>();
        for (CombatOption phase : CombatOption.values()) {
            list.put(phase.getId(), phase.getName());
        }
        return list;
    }

    public void printCombatOption() {
        System.out.println("===============");
        System.out.println("[?] chose combat option for " + name);
        this.options.forEach((key, value) -> {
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

    // 统一处理输入流关闭检测
    private String readInput() throws IOException {
        String text = reader.readLine();

        if(text == null) {
            throw new EOFException("Input closed");
        }

        return text;
    }

    public CombatOption selectCombatOption() throws IOException {
        while(true) {
            printCombatOption();
            String text = readInput();
            CombatOption option = CombatOption.getByText(text);
            if(option != null) {
                return option;
            }
            System.out.println("===============");
            System.out.println("Invalid combat action.");
            System.out.println("===============");
        }
    }
    
    public Action selectAction() throws IOException {
        while(true) {
            // 获取 action 列表
            printActionList();

            String text = readInput();
            // 获取选项
            ActionOption option = ActionOption.getById(text);
            if(option != null) {
                // 返回对应action
                return option.getAction();
            }
            System.out.println("===============");
            System.out.println("Invalid action.");
            System.out.println("===============");
        }

    }

}