package items.item;

import java.util.List;
import java.util.ArrayList;

public class ItemStack {
    private ItemDefinition item;
    private int quantity; 
    
    public ItemStack(ItemDefinition item, int quantity) {
        this.item = item;
        this.quantity = Math.max(Math.min(item.maxStack(), quantity), 0);
    }

    // 拷贝构造函数
    public ItemStack(ItemStack other) {
        this.item = other.item;
        this.quantity = other.quantity;
    }

    // 创建多组物品时（不用该方法创建时默认最大创建一组）
    public static List<ItemStack> split(ItemDefinition item, int quantity) {
        if(item.maxStack() == 0) {
            return null;
        }
        List<ItemStack> stacks = new ArrayList<>();
        // 保存当前，随时更新
        int currentQuantity = quantity;
        while(currentQuantity > 0) {
            stacks.add(new ItemStack(item, currentQuantity));
            // 更新剩余数量
            currentQuantity -= item.maxStack();
        }
        return stacks;
    }

    public ItemDefinition getItem() {
        return item;
    }

    public void setItem(ItemDefinition item) {
        this.item = item;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if(quantity > this.item.maxStack()) {
            throw new IllegalArgumentException("Overflow: " + this.item.id());
        }
        this.quantity = Math.max(Math.min(item.maxStack(), quantity), 0);
    }
}