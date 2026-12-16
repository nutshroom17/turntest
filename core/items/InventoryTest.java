package items;

import java.util.Map;

import items.inventory.ItemInventory;
import items.inventory.ItemInventory.ItemInfo;
import items.item.ItemStack;
import items.item.Items;

public class InventoryTest {
    public static void main(String[] args) {
        ItemInventory mybag = new ItemInventory();
        mybag.add(new ItemStack(Items.MOONLIGHT_HERB, 3));
        mybag.add(ItemStack.split(Items.RED_MUSHROOM, 20));
        mybag.add(ItemStack.split(Items.MOONLIGHT_HERB, 198));
        mybag.add(ItemStack.split(Items.RED_MUSHROOM, 120));

        // 显示背包数据（渲染层）
        Map<Integer, ItemInfo> stackInfo = mybag.showStackInfo();
        System.out.println("================================================");
        System.out.println("My bag: ");
        if(stackInfo.size() == 0) {
            System.out.println(" >Empty.");
        } else {
            stackInfo.forEach((id, itemInfo) -> {
                System.out.println(" >[item " + id + "] name: '" + itemInfo.name() + "'; remain: " + itemInfo.quantity() + ".");
            }); 
        }
        System.out.println("================================================");
    }
}