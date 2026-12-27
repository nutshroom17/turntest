package console;

import java.io.BufferedReader;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import asset.action.Actions;
import asset.definition.ActionDefinition;
import asset.definition.Item;
import asset.inventory.Inventory;
import asset.inventory.InventoryEntry;
import asset.inventory.Inventory.ItemInfo;
import asset.item.ItemStack;
import asset.item.Items;

public class ConsoleInput {
    BufferedReader reader;
    private String name = "";
    private Map<String, String> options;
    private Map<String, String> actions;
    public ConsoleInput() {
        reader = new BufferedReader(new InputStreamReader(System.in));
        this.options = getCombatOptions();
        this.actions = getActionList();
    }

    public ConsoleInput setName(String name) {
        this.name = name;
        return this;
    }
    private Map<String, String> getActionList() {
        Map<String, String> list = new HashMap<>();
        // enum.values() 可以取所有值
        for (ActionOption phase : ActionOption.values()) {
            list.put(phase.getId(), phase.getAction().name());
        }
        return list;
    }

    private Map<String, String> getCombatOptions() {
        Map<String, String> list = new HashMap<>();
        for (CombatOption phase : CombatOption.values()) {
            list.put(phase.getId(), phase.getName());
        }
        return list;
    }

    private void printCombatOption() {
        System.out.println("===============");
        System.out.println("[?] choose combat option for " + name);
        this.options.forEach((key, value) -> {
            System.out.println(" > " + key + ") " + value);
        });
        System.out.println("===============");
    }

    private void printActionList() {
        System.out.println("===============");
        System.out.println("[?] choose action for " + name);
        this.actions.forEach((key, value) -> {
            System.out.println(" > " + key + ") " + value);
        });
        System.out.println("===============");
    }

    private BufferedReader input() {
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
    
    public ActionDefinition selectAction() throws IOException {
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

    public InventoryEntry selectItem(Inventory inventory) throws IOException {
        while(true) {
            Map<Integer, ItemInfo> items = inventory.showStackInfo();
            if(inventory.showStackInfo().size() == 0) {
                System.out.println("===============");
                System.out.println("No item.");
                System.out.println("===============");
                return null;
            }
            // 获取手牌列表
            System.out.println("===============");
            System.out.println("[?] choose item for " + name);
            for(int i = 0; i < items.size(); i++) {
                System.out.println(" > " + (i + 1) + ") " + items.get(i + 1).name() + " remaining: " + items.get(i + 1).quantity());
            }
            System.out.println("===============");

            String text = readInput();
            int selected = 0;
            if(!text.isBlank()) {
                selected = Integer.parseInt(text);
            }
            // 获取选项
            if(selected != 0 && selected <= items.size()) {
                // 返回对应action
                
                return inventory.selectAt(selected - 1);
            }
            System.out.println("===============");
            System.out.println("Invalid action.");
            System.out.println("===============");
        }
        // 如何设计无物品时返回？
    }
    public ActionDefinition selectCard(List<ActionDefinition> hands) throws IOException {
        while(true) {
            if(hands.isEmpty()) {
                System.out.println("===============");
                System.out.println("Nothing can do.");
                System.out.println("===============");
                return Actions.EMPTY;
            }
            // 获取手牌列表
            System.out.println("===============");
            System.out.println("[?] choose action for " + name);
            for(int i = 0; i < hands.size(); i++) {
                System.out.println(" > " + (i + 1) + ") " + hands.get(i).name() + "  -cost: " + hands.get(i).cost());
            }
            System.out.println("===============");

            String text = readInput();
            int selected = 0;
            if(!text.isBlank()) {
                selected = Integer.parseInt(text);
            }
            // 获取选项
            if(selected != 0 && selected <= hands.size()) {
                // 返回对应action
                return hands.get(selected - 1);
            }
            System.out.println("===============");
            System.out.println("Invalid action.");
            System.out.println("===============");
        }
    }
}