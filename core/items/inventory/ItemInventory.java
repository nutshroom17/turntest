package items.inventory;

import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

import items.item.ItemStack;

public class ItemInventory {
    private final List<ItemStack> itemStacks;
    private final int capacity = 32;
    public ItemInventory() {
        this.itemStacks = new ArrayList<>();
    }
    public int add(List<ItemStack> newStacks) {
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
    public int add(ItemStack newStack) {
        if(newStack == null) {
            return 0;
        }
        if(newStack.getQuantity() == 0) {
            return 0;
        }
        // 初始化剩余量
        int remaining = newStack.getQuantity();
        // 查找背包，询问所有格子是否可合并
        for(ItemStack currentStack : itemStacks) {
            if(newStack.getItem().id().equals(currentStack.getItem().id())) {
                // 未满即可合并
                if(currentStack.getQuantity() < currentStack.getItem().maxStack()) {
                    // 合并时更新剩余量
                    remaining = mergeStack(currentStack, remaining);
                    if(remaining == 0) {
                        // 若添加完毕则退出
                        return newStack.getQuantity();
                    }
                }
            }
        }
        // 更新数量

        // 检查最大数量，询问是否可添加
        if(!checkCapacity()) {
            // 若不可追加，则返回全部数量 - 剩余数量
            return newStack.getQuantity() - remaining;
        }
        itemStacks.add(new ItemStack(newStack.getItem(), remaining));
        // 返回全部数量
        return newStack.getQuantity();
    }

    // 同类合并处理
    private int mergeStack(ItemStack currentStack, int remaining) {
        // 检测最大可合并数量
        int mergedQuantity = currentStack.getItem().maxStack() - currentStack.getQuantity();
        // 保存新堆叠物品数量
        int newStackQuantity = remaining;
        // 设置合并后新堆叠物品数量（最大合并数量 - 新堆叠物品数量 / 或0）
        // newStack.setQuantity(newStackQuantity - mergedQuantity);
        // 原物品合并后数量（最小为新堆叠物品剩余数量，最大为加满）
        currentStack.add(Math.min(mergedQuantity, newStackQuantity));
        /*
         * 12.16 更新，不再实时设置，而是暂时返回剩余量 
         */
        return Math.max(newStackQuantity - mergedQuantity, 0);
    }
    public void remove() {

    }
    public int getQuantity(ItemStack itemStack) {
        return itemStack.getQuantity();
    }
    public String getId(ItemStack itemStack) {
        return itemStack.getItem().id();
    }
    public String getName(ItemStack itemStack) {
        return itemStack.getItem().name();
    }
    // public boolean checkEnough() {
    //     return false;
    // }
    public boolean checkCapacity() {
        if(itemStacks.size() == capacity) {
            return false;
        }
        return true;
    }
    // 储存背包可暴露信息
    public record ItemInfo(
        String name,
        int quantity
    ) {}

    // 查看背包信息
    public Map<Integer, ItemInfo> showStackInfo() {
        Map<Integer, ItemInfo> stackInfo = new HashMap<>();
        ItemInfo itemInfo;
        if(itemStacks.size() == 0) {
            return Map.of();
        }
        for(int i = 0; i < itemStacks.size(); i++) {
            itemInfo = new ItemInfo(getName(itemStacks.get(i)), getQuantity(itemStacks.get(i)));
            stackInfo.put(i + 1, itemInfo);
        }
        return stackInfo;

    }
}