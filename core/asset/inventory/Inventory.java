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

    // id 逕ｨadd謗･蜿｣
    public int add(String id, int quantity) {
        if(id == null || id.equals("")) {
            throw new IllegalArgumentException("Invalid id: Inventory.add;");
        }
        return add(ItemStack.split(id, quantity));
    }
    // items 逕ｨadd謗･蜿｣
    public int add(ItemDefinition item, int quantity) {
        return add(ItemStack.split(item, quantity));
    }

    // 驕灘�ｷ蝣�split逕ｨ謗･蜿｣
    private int add(List<ItemStack> newStacks) {
        // 譌�迚ｩ蜩∵慮霑泌屓
        if(newStacks == null) {
            return 0;
        }
        int added = 0;
        for(ItemStack newStack : newStacks) {
            added += add(newStack);
        }
        return added;
    }

    // 蠅槫刈驕灘�ｷ
    // 霑泌屓闔ｷ蜿匁焚驥�
    private int add(ItemStack newStack) {
        // 荳ｺnull謚･髞�
        if(newStack == null) {
            throw new IllegalArgumentException("Invalid stack: ItemInventory.add;");
        }
        // 荳ｺ0荳肴ｷｻ蜉�
        if(newStack.getQuantity() == 0) {
            return 0;
        }
        // 蜷亥ｹｶ蜷檎ｱｻ迚ｩ蜩�
        int mergedQuantity = merge(newStack);
        int currentQuantity = newStack.getQuantity() - mergedQuantity;
        // 闍･譌�蜿ｯ豺ｻ蜉�鬘ｹ逶ｮ�ｼ梧署蜑咲ｻ鍋ｮ�
        if (currentQuantity == 0) {
            return mergedQuantity;
        }
        // 譽�譟･譛�螟ｧ螳ｹ驥擾ｼ瑚ｯ｢髣ｮ譏ｯ蜷ｦ蜿ｯ豺ｻ蜉�
        if(!checkCapacity()) {
            // 闍･荳榊庄霑ｽ蜉��ｼ悟�呵ｿ泌屓蟾ｲ闔ｷ蜿匁焚驥�
            return newStack.getQuantity() - currentQuantity;
        }
        // 豁｣蠑丞髄譁ｰ讒ｽ驥瑚ｿｽ蜉�
        entries.add(new ItemStack(newStack.getItem(), currentQuantity));
        // 霑泌屓蜈ｨ驛ｨ謨ｰ驥�
        return newStack.getQuantity();
    }

    // 蜷檎ｱｻ蜷亥ｹｶ螟�逅� 蜀�驛ｨ迚�
    private int merge(ItemStack newStack) {
        // unique迚ｩ蜩∽ｸ榊粋蟷ｶ
        if(newStack.isUnique()) return 0;
        return merge(newStack.getItem(), newStack.getQuantity());
    }

    // 蜷檎ｱｻ蜷亥ｹｶ螟�逅�
    // 12.16 蜊�郤ｧ荳ｺ荳榊�荳企剞蜷亥ｹｶ�ｼ悟庄螟夜Κ蜷亥ｹｶ縲ょ庄逕ｨ莠取紛逅�閭悟桁縲∽ｸ�髞ｮ陦･蜈ｨ遲�
    public int merge(ItemDefinition item, int quantity) {
        if(item == null) {
            throw new IllegalArgumentException("Invalid item: ItemInventory.merge;");
        }
        if(quantity < 0) {
            throw new IllegalArgumentException("Invalid quantity: ItemInventory.merge;");
        }
        // unique迚ｩ蜩∽ｸ榊粋蟷ｶ
        if(item.unique()) return 0;
        int mergedQuantity = 0;
        // 譟･謇ｾ閭悟桁�ｼ瑚ｯ｢髣ｮ謇�譛画�ｼ蟄先弍蜷ｦ蜿ｯ蜷亥ｹｶ
        for(InventoryEntry currentEntry : entries) {
            if(currentEntry instanceof ItemStack currentStack) {
                if(item.id().equals(currentStack.getId())) {
                    // 蝣�譛ｪ貊｡蜊ｳ蜿ｯ蜷亥ｹｶ
                    if(!currentStack.isFull()) {
                        // 隶ｰ蠖募黄菴咎��
                        int remaining = quantity - mergedQuantity;
                        // 豈乗ｬ｡蜷亥ｹｶ隶ｰ蠖戊｢ｫ蜷亥ｹｶ謨ｰ驥�
                        int merged = Math.min(currentStack.getSpace(), remaining);
                        // 蜷亥ｹｶ
                        currentStack.add(merged);
                        // 扈溯ｮ｡蜷亥ｹｶ謨ｰ驥�
                        mergedQuantity += merged;
                        // 闍･髱�蝪ｫ蜈�豸郁�怜ｮ梧焚驥擾ｼ檎ｦｻ蠑�蠕ｪ邇ｯ
                        if (mergedQuantity == quantity) {
                            break;
                        }
                    }
                }
            }
        }
        // 霑泌屓陲ｫ蜷亥ｹｶ謨ｰ驥�
        return mergedQuantity;
    }

    // items 逕ｨ遘ｻ髯､謗･蜿｣
    public void remove(ItemDefinition item, int quantity) {
        remove(item.id(), quantity);
    }

    // 遘ｻ髯､�ｼ瑚�ｪ蜉ｨ莉取怙蜷惹ｸ�扈�荳ｭ遘ｻ髯､
    public void remove(String id, int quantity) {
        if(id == null || quantity < 0) {
            throw new IllegalArgumentException("Invalid operation: ItemInventory.remove();");
        }
        // 遘ｻ髯､陬�螟�

        // 遘ｻ髯､迚ｩ蜩�
        if(Items.getById(id) instanceof ItemDefinition) {
            // 隶｡邂怜ｽ灘燕id逧�諤ｻ謨ｰ
            int remaining = 0;
            for(InventoryEntry entry : entries) {
                if(id.equals(entry.getId())){
                    remaining += entry.getQuantity();
                }
            }
            if(quantity > remaining) {
                throw new IllegalArgumentException("Remaining not enough: ItemInventory.remove();");
            }
            // [螟�豕ｨ] 譛ｪ譚･謖�螳壽�ｼ蟄先慮�ｼ瑚ｦ∽ｽｿ逕ｨ隸･蜉溯�ｽ�ｼ郁�ｪ蜉ｨ謇｣髯､�ｼ牙�磯″蜴�蟇ｻ謇ｾ隨ｬ荳�荳ｪ荳堺ｸｺ貊｡逧�驕灘�ｷ蝣�
            // for(ItemStack stack : entries) {
            //     if(id.equals(stack.getId()) && !stack.isFull()){
            //     }
            // }
            int currentQuantity = quantity;
            // 騾�蜷大ｾｪ邇ｯ�ｼ御ｻ取怙蜷主ｼ�蟋区衍謇ｾ
            for(int i = entries.size() - 1; i >= 0 && currentQuantity > 0; i--) {
                if(entries.get(i).getId().equals(id)) {
                    ItemStack currentStack = (ItemStack)entries.get(i);
                    int removed = Math.min(currentQuantity, currentStack.getQuantity());
                    currentStack.remove(removed);
                    currentQuantity -= removed;
                    // 螯よ棡蠖灘燕蝣�謨ｰ驥丞�丈ｸｺ 0 �ｼ檎ｧｻ髯､
                    if (currentStack.isEmpty()) {
                        entries.remove(i);
                    }

                }
            }
        }
    }

    // 謖永d蜈ｨ莉ｶ蛻�髯､
    // 霑泌屓蛻�髯､莉ｶ謨ｰ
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
    
    // 蛯ｨ蟄倩レ蛹�蜿ｯ證ｴ髴ｲ菫｡諱ｯ
    public record ItemInfo(
        String id,
        String name,
        int quantity
    ) {}

    // 譟･逵玖レ蛹�菫｡諱ｯ
    // [蠕�菫ｮ謾ｹ] LinkedHashMap
    public Map<Integer, ItemInfo> showStackInfo() {
        // 蛻帛ｻｺ閭悟桁隸募崟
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

    // 遘ｻ髯､荳�謨ｴ譬�
    public int removeAllAt(InventoryEntry entry) {
        boolean removed = entries.remove(entry);
        int removedCount = 0;
        if(removed) {
            removedCount += entry.getQuantity();
        }
        return removedCount;
    }

    // 蠖捺�育ｧｻ髯､1荳ｪ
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

    // 蠖捺�育ｧｻ髯､譛�螟ｧ荳崎ｶ�霑�蠖灘燕荳ｪ謨ｰ荳ｪ
    public int removeAt(int entryNo, int quantity) {
        InventoryEntry entry = selectAt(entryNo);
        if(entry == null) {
            return 0;
        }
        return remove(entry, quantity);
    }

    // 蠖捺�育ｧｻ髯､譛�螟ｧ荳崎ｶ�霑�蠖灘燕荳ｪ謨ｰ荳ｪ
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