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
    public ConsoleInput() {
        reader = new BufferedReader(new InputStreamReader(System.in));
    }

    public ConsoleInput setName(String name) {
        this.name = name;
        return this;
    }

    // 统一处理输入流关闭检测
    private String readInput() throws IOException {
        String text = reader.readLine();

        if(text == null) {
            throw new EOFException("Input closed");
        }

        return text;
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
            System.out.println();
            System.out.println(" > 0) skip");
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
            if(selected == 0) {
                // 返回对应action
                return null;
            }
            System.out.println("===============");
            System.out.println("Invalid action.");
            System.out.println("===============");
        }
    }
}