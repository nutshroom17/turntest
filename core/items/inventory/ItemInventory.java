package items.inventory;

import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import items.item.ItemStack;

public class ItemInventory {
    private final List<ItemStack> itemStacks;
    private final int capacity = 32;
    public ItemInventory() {
        this.itemStacks = new ArrayList<>();
    }

    // 道具堆split用接口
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

    // 增加道具
    // 返回获取数量
    public int add(ItemStack newStack) {
        // 为null不添加
        if(newStack == null) {
            return 0;
        }
        // 为0不添加
        if(newStack.getQuantity() == 0) {
            return 0;
        }
        // 初始化新加物品当前数量
        // 12.16 修改 为了不与背包持有量混淆，外部获取时统一为current
        int currentQuantity = newStack.getQuantity();
        // 查找背包，询问所有格子是否可合并
        for(ItemStack currentStack : itemStacks) {
            if(newStack.getItem().id().equals(currentStack.getItem().id())) {
                // 未满即可合并
                if(currentStack.getQuantity() < currentStack.getItem().maxStack()) {
                    // 合并时更新剩余量
                    currentQuantity = merge(currentStack, currentQuantity);
                    if(currentQuantity == 0) {
                        // 若添加完毕则退出
                        return newStack.getQuantity();
                    }
                }
            }
        }
        // 检查最大数量，询问是否可添加
        if(!checkCapacity()) {
            // 若不可追加，则返回已获取数量
            return newStack.getQuantity() - currentQuantity;
        }
        itemStacks.add(new ItemStack(newStack.getItem(), currentQuantity));
        // 返回全部数量
        return newStack.getQuantity();
    }

    // 同类合并处理
    // 12.16 [备注] 感觉改成public可以用来自动补齐，外界如商店或箱子直接适用这个量？或者重新设计？
    private int merge(ItemStack currentStack, int currentQuantity) {
        // 检测最大可合并数量
        int mergedQuantity = currentStack.getItem().maxStack() - currentStack.getQuantity();
        // 保存新堆叠物品数量
        int newStackQuantity = currentQuantity;
        // 原物品合并后数量（最小为新堆叠物品剩余数量，最大为加满）
        currentStack.add(Math.min(mergedQuantity, newStackQuantity));
        // 返回被合并后当前剩余数量
        return Math.max(newStackQuantity - mergedQuantity, 0);
    }

    // 移除，自动从最后一组中移除
    public void remove(String id, int quantity) {
        if(id == null || quantity < 0) {
            throw new IllegalArgumentException("Invalid operation: ItemInventory.remove();");
        }
        // 计算当前id的总数
        int remaining = 0;
        for(ItemStack stack : itemStacks) {
            if(id.equals(stack.getItem().id())){
                remaining += stack.getQuantity();
            }
        }
        if(quantity > remaining) {
            throw new IllegalArgumentException("Remaining not enough: ItemInventory.remove();");
        }
        // [备注] 未来指定格子时，要使用该功能（自动扣除）先遍历寻找第一个不为满的道具堆
        // for(ItemStack stack : itemStacks) {
        //     if(id.equals(stack.getItem().id()) && stack.getQuantity() < stack.getItem().maxStack()){
        //     }
        // }
        int currentQuantity = quantity;
        for(int i = itemStacks.size() - 1; i >= 0; i--) {
            if(itemStacks.get(i).getItem().id().equals(id)) {
                while (currentQuantity > 0) {
                    ItemStack currentStack = itemStacks.get(i);
                    int removed = Math.min(currentQuantity, currentStack.getQuantity());
                    currentStack.remove(removed);
                    currentQuantity -= removed;
                }
            }
        }
    }

    // 按id删除
    public void removeById(String id) {
        if(id == null) {
            throw new IllegalArgumentException("Invalid operation: ItemInventory.removeById();");
        }
        for(ItemStack stack : itemStacks) {
            if(id.equals(stack.getItem().id())){
                stack.remove(stack.getQuantity());
            }
        }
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
    // [待修改] LinkedHashMap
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