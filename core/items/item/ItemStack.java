package items.item;

import java.util.List;
import java.util.ArrayList;

public class ItemStack {
    private final ItemDefinition item;
    private int quantity;
    
    public ItemStack(ItemDefinition item, int quantity) {
        this.item = item;
        quantityValidator(quantity);
        this.quantity = quantity;
    }

    // 拷贝构造函数
    public ItemStack(ItemStack other) {
        this.item = other.item;
        this.quantity = other.quantity;
    }

    // 创建多组物品时（不用该方法创建时默认最大创建一组）
    public static List<ItemStack> split(ItemDefinition item, int quantity) {
        // 最大数量为 0 时返回空list
        if(item.maxStack() == 0) {
            return List.of();
        }
        List<ItemStack> stacks = new ArrayList<>();
        // 保存当前，随时更新
        int currentQuantity = quantity;
        while(currentQuantity > 0) {
            // Math.min(currentQuantity, item.maxStack()) 防止触发非法检查机制
            stacks.add(new ItemStack(item, Math.min(currentQuantity, item.maxStack())));
            // 更新剩余数量
            currentQuantity -= item.maxStack();
        }
        return stacks;
    }

    // 增加数量
    public void add(int quantity) {
        quantityValidator(quantity);
        int newQuantity = this.quantity + quantity;
        quantityValidator(newQuantity);
        this.quantity = newQuantity;
    }

    // 减少数量
    public void remove(int quantity) {
        quantityValidator(quantity);
        int newQuantity = this.quantity - quantity;
        quantityValidator(newQuantity);
        this.quantity = newQuantity;
    }

    // 检测数量合法性
    private void quantityValidator(int quantity) {
        if(quantity > this.item.maxStack()) {
            throw new IllegalArgumentException("Overflow: " + this.item.id());
        }
        if(quantity < 0) {
            throw new IllegalArgumentException("Negative quantity: " + this.item.id());
        }
    }

    public ItemDefinition getItem() {
        return item;
    }

    public int getQuantity() {
        return quantity;
    }

}