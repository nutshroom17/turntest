package asset.inventory;

import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

import asset.definition.EquipmentDefinition;
import asset.definition.Item;
import asset.definition.ItemDefinition;
import asset.equipment.Equipment;
import asset.item.ItemStack;
import asset.item.Items;

/**
 * [1] add(id, quantity)      -> return added <br>
 * [2] add(item, quantity)    -> return added <br>
 * [3] remove(id, quantity)   -> return nothing <br>
 * [4] remove(item, quantity) -> return nothing <br>
 * [5] merge(id, quantity)    -> return merged <br>
 * [6] merge(item, quantity)  -> return merged <br>
 *  removeAll(id)
 */
public class Inventory {
    private final List<InventoryEntry> entries;
    private final int capacity = 32;
    public Inventory() {
        this.entries = new ArrayList<>();
    }


    public int add(InventoryEntry item) {
        if(!checkCapacity()) {
            return 0;
        }
        if(item instanceof Equipment equipment) {
            entries.add(equipment);
            return 1;
        }
        if(item instanceof ItemStack stack)  {
            return add(stack);
        }
        throw new IllegalStateException("Ivalid item type.");
    }

    // id 用add接口
    public int add(String id, int quantity) {
        if(id == null || id.equals("")) {
            throw new IllegalArgumentException("Invalid id: Inventory.add;");
        }
        return add(ItemStack.split(id, quantity));
    }
    // items 用add接口
    public int add(ItemDefinition item, int quantity) {
        return add(ItemStack.split(item, quantity));
    }

    // 道具堆split用接口
    private int add(List<ItemStack> newStacks) {
        // 无物品时返回
        if(newStacks == null) {
            return 0;
        }
        int added = 0;
        for(ItemStack newStack : newStacks) {
            added += add(newStack);
        }
        return added;
    }

    // 增加道具
    // 返回获取数量
    private int add(ItemStack newStack) {
        // 为null报错
        if(newStack == null) {
            throw new IllegalArgumentException("Invalid stack: ItemInventory.add;");
        }
        // 为0不添加
        if(newStack.getQuantity() == 0) {
            return 0;
        }
        // 合并同类物品
        int mergedQuantity = merge(newStack);
        int currentQuantity = newStack.getQuantity() - mergedQuantity;
        // 若无可添加项目，提前结算
        if (currentQuantity == 0) {
            return mergedQuantity;
        }
        // 检查最大容量，询问是否可添加
        if(!checkCapacity()) {
            // 若不可追加，则返回已获取数量
            return newStack.getQuantity() - currentQuantity;
        }
        // 正式向新槽里追加
        entries.add(new ItemStack(newStack.getItem(), currentQuantity));
        // 返回全部数量
        return newStack.getQuantity();
    }

    // 同类合并处理 内部版
    private int merge(ItemStack newStack) {
        // unique物品不合并
        if(newStack.isUnique()) return 0;
        return merge(newStack.getItem(), newStack.getQuantity());
    }

    // 同类合并处理
    // 12.16 升级为不分上限合并，可外部合并。可用于整理背包、一键补全等
    public int merge(ItemDefinition item, int quantity) {
        if(item == null) {
            throw new IllegalArgumentException("Invalid item: ItemInventory.merge;");
        }
        if(quantity < 0) {
            throw new IllegalArgumentException("Invalid quantity: ItemInventory.merge;");
        }
        // unique物品不合并
        if(item.unique()) return 0;
        int mergedQuantity = 0;
        // 查找背包，询问所有格子是否可合并
        for(InventoryEntry currentEntry : entries) {
            if(currentEntry instanceof ItemStack currentStack) {
                if(item.id().equals(currentStack.getId())) {
                    // 堆未满即可合并
                    if(!currentStack.isFull()) {
                        // 记录剩余量
                        int remaining = quantity - mergedQuantity;
                        // 每次合并记录被合并数量
                        int merged = Math.min(currentStack.getSpace(), remaining);
                        // 合并
                        currentStack.add(merged);
                        // 统计合并数量
                        mergedQuantity += merged;
                        // 若靠填充消耗完数量，离开循环
                        if (mergedQuantity == quantity) {
                            break;
                        }
                    }
                }
            }
        }
        // 返回被合并数量
        return mergedQuantity;
    }

    // items 用移除接口
    public void remove(ItemDefinition item, int quantity) {
        remove(item.id(), quantity);
    }

    // 移除，自动从最后一组中移除
    public void remove(String id, int quantity) {
        if(id == null || quantity < 0) {
            throw new IllegalArgumentException("Invalid operation: ItemInventory.remove();");
        }
        // 移除装备

        // 移除物品
        if(Items.getById(id) instanceof ItemDefinition) {
            // 计算当前id的总数
            int remaining = 0;
            for(InventoryEntry entry : entries) {
                if(id.equals(entry.getId())){
                    remaining += entry.getQuantity();
                }
            }
            if(quantity > remaining) {
                throw new IllegalArgumentException("Remaining not enough: ItemInventory.remove();");
            }
            // [备注] 未来指定格子时，要使用该功能（自动扣除）先遍历寻找第一个不为满的道具堆
            // for(ItemStack stack : entries) {
            //     if(id.equals(stack.getId()) && !stack.isFull()){
            //     }
            // }
            int currentQuantity = quantity;
            // 逆向循环，从最后开始查找
            for(int i = entries.size() - 1; i >= 0 && currentQuantity > 0; i--) {
                if(entries.get(i).getId().equals(id)) {
                    ItemStack currentStack = (ItemStack)entries.get(i);
                    int removed = Math.min(currentQuantity, currentStack.getQuantity());
                    currentStack.remove(removed);
                    currentQuantity -= removed;
                    // 如果当前堆数量减为 0 ，移除
                    if (currentStack.isEmpty()) {
                        entries.remove(i);
                    }

                }
            }
        }
    }

    // 按id全件删除
    // 返回删除件数
    public int removeAllById(String id) {
        if(id == null || id.equals("")) {
            throw new IllegalArgumentException("Invalid operation: ItemInventory.removeById;");
        }
        int removed = 0;
        // 
        for (int i = entries.size() - 1; i >= 0; i--) {
            InventoryEntry entry = entries.get(i);
            if (id.equals(entry.getId())) {
                removed += entry.getQuantity();
                entries.remove(i);
            }
        }
        return removed;
    }

    private boolean checkCapacity() {
        if(entries.size() == capacity) {
            return false;
        }
        return true;
    }

    public boolean isEmpty() {
        return entries.size() == 0;
    }
    
    // 储存背包可暴露信息
    public record ItemInfo(
        String id,
        String name,
        int quantity
    ) {}

    // 查看背包信息
    // [待修改] LinkedHashMap
    public Map<Integer, ItemInfo> showStackInfo() {
        // 创建背包试图
        Map<Integer, ItemInfo> stackInfo = new LinkedHashMap<>();
        ItemInfo itemInfo;
        if(isEmpty()) {
            return Map.of();
        }
        for(int i = 0; i < entries.size(); i++) {
            itemInfo = new ItemInfo(entries.get(i).getId(),entries.get(i).getName(), entries.get(i).getQuantity());
            stackInfo.put(i + 1, itemInfo);
        }
        return stackInfo;

    }

    public InventoryEntry selectAt(int entryNo){
        if(entryNo > entries.size()) {
            return null;
        }
        return entries.get(entryNo);
    }

    // 移除一整栈
    public int removeAllAt(InventoryEntry entry) {
        boolean removed = entries.remove(entry);
        int removedCount = 0;
        if(removed) {
            removedCount += entry.getQuantity();
        }
        return removedCount;
    }

    // 当栈移除1个
    public int removeOne(InventoryEntry entry) {
        if(entry == null) {
            return 0;
        }
        if(entry.getQuantity() == 1) {
            removeAllAt(entry);
            return 1;
        }
        if(entry instanceof ItemStack stack) {
            stack.remove(1);
            return 1;
        }
        throw new IllegalStateException("Invalid inventory entry.");
    }

    public int removeOneAt(int entryNo) {
        return removeAt(entryNo, 1);
    }

    // 当栈移除最大不超过当前个数个
    public int removeAt(int entryNo, int quantity) {
        InventoryEntry entry = selectAt(entryNo);
        if(entry == null) {
            return 0;
        }
        return remove(entry, quantity);
    }

    // 当栈移除最大不超过当前个数个
    public int remove(InventoryEntry entry, int quantity) {
        if(entry == null) {
            return 0;
        }
        if(entry.getQuantity() == quantity) {
            entries.remove(entry);
            return entry.getQuantity();
        }
        if(entry instanceof ItemStack stack) {
            stack.remove(quantity);
            return quantity;
        }
        throw new IllegalStateException("Invalid inventory entry.");
    }
}