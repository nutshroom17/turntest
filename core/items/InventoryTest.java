package items;

import java.util.Map;

import items.inventory.ItemInventory;
import items.inventory.ItemInventory.ItemInfo;
import items.item.Items;

public class InventoryTest {
    public static void main(String[] args) {
        ItemInventory mybag = new ItemInventory();

        // 用注册表添加
        mybag.add(Items.MOONLIGHT_HERB, 3);
        mybag.add(Items.RED_MUSHROOM, 20);

        // 用id添加
        mybag.add("moonlight_herb", 198);
        mybag.add("red_mushroom", 120);

        // 用注册表删除/用id删除
        mybag.remove(Items.MOONLIGHT_HERB, 12);
        mybag.remove("red_mushroom", 42);

        // 全件删除
        // mybag.removeAll("moonlight_herb");


        // 显示背包数据（渲染层）
        Map<Integer, ItemInfo> stackInfo = mybag.showStackInfo();
        System.out.println("================================================");
        System.out.println("My bag: ");
        if(stackInfo.size() == 0) {
            System.out.println(" >Empty.");
        } else {
            stackInfo.forEach((id, itemInfo) -> {
                System.out.println(" >[item " + id + "] name: '" + itemInfo.name() + "'; remaining: " + itemInfo.quantity() + ".");
            }); 
        }
        System.out.println("================================================");
    }
}