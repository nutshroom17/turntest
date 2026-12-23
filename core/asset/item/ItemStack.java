package asset.item;

import java.util.List;

import asset.definition.Item;
import asset.definition.ItemDefinition;
import asset.inventory.InventoryEntry;
import effect.Effect;
import effect.EffectInfo;

import java.util.ArrayList;

/**
 * [1]  ItemStack(stack) <br>
 * [2]  ItemStack.split(id, quantity) <br>
 * [3]  ItemStack.split(item, quantity) <br>
 * [4]  add(quantity) <br>
 * [5]  remove(quantity) <br>
 * [6]  getItem() <br>
 * [7]  getQuantity() <br>
 * [8]  getId() <br>
 * [9]  getName() <br>
 * [10] getMaxStack() <br>
 * [11] isFull() <br>
 * [12] isEmpty() <br>
 * [13] getSpace() <br>
 */
public class ItemStack implements InventoryEntry {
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

    // 多组物品id入口
    public static List<ItemStack> split(String id, int quantity) {
        return ItemStack.split(Items.getById(id), quantity);
    }

    // 创建多组物品时（不用该方法创建时默认最大创建一组）
    public static List<ItemStack> split(ItemDefinition item, int quantity) {
        List<ItemStack> stacks = new ArrayList<>();
        if(item instanceof ItemDefinition itemDef) {
            
            if(quantity < 0) {
                throw new IllegalArgumentException("Invalid quantity: ItemStock.split;");
            }
            // 最大数量为 0 时返回空list
            if(itemDef.maxStack() == 0) {
                return List.of();
            }

            // 保存当前，随时更新
            int currentQuantity = quantity;
            while(currentQuantity > 0) {
                // Math.min(currentQuantity, item.maxStack()) 防止触发非法检查机制
                stacks.add(new ItemStack(itemDef, Math.min(currentQuantity, itemDef.maxStack())));
                // 更新剩余数量
                currentQuantity -= itemDef.maxStack();
            }
            return stacks;
        }
        throw new IllegalStateException("Ivalid item for spliting.");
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

    public String getId() {
        return item.id();
    }

    public String getName() {
        return item.name();
    }

    public int getMaxStack() {
        return item.maxStack();
    }

    public boolean isFull() {
        return quantity == item.maxStack();
    }

    public boolean isEmpty() {
        return quantity == 0;
    }

    public int getSpace() {
        return item.maxStack() - quantity;
    }
    public boolean isUnique() {
        return item.unique();
    }
    public EffectInfo getEffect() {
        return item.itemEffect();
    }

}