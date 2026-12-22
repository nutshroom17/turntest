package asset.item;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import asset.definition.ItemDefinition;
import asset.equipment.Equipment.EquipmentSlot;
import asset.equipment.Equipments;
import effect.Effect;
import effect.Effect.EffectType;
import effect.Effect.Recipient;
import entity.sofia.BonusStats;
import asset.definition.EquipmentDefinition;
import asset.definition.Item;

/**
 * 物品注册表
 * 物品取得方式：inventory.add(new ItemStak(Items.MOONLIGHT_HERB, 1));
 * 多组物品时：
 * 说明：static final只要类被创建就不会在外部被修改而且运行时一直在内存里
 */
public class Items {
    // 新建注册表
    private static final Map<String, Item> ITEM_TEMPLATE = new HashMap<>();
    // 防止实例化
    private Items() {

        
    }

    // 注册行为。因为是static final，所以只有第一次访问Items类时实行注册。
    // 1. 游戏刚启动，还没用到 Items 类时 -> 内存中还没有 MOONLIGHT_HERB，register() 尚未运行。
    // 2. 玩家第一次捡到物品，执行 inventory.add ↓
    //    a) 创建 ITEM_TEMPLATE
    //    b) 执行 register(new ItemDefinition(...)) -> 存入 Map，赋值给 MOONLIGHT_HERB
    //    c) 类加载完毕。拿到 MOONLIGHT_HERB 的内存地址，new 出第一个 ItemStack(地址, 数量)
    // 3. 玩家第二次物品，直接跳过 static 初始化代码，拿到同一个内存地址。
    public static final Item MOONLIGHT_HERB = register(new ItemDefinition(
        ItemConstants.MOONLIGHT_HERB_ID,
        ItemConstants.MOONLIGHT_HERB_NAME,
        5,
        99,
        false,
        new Effect()
        .addEffect(
            (a, r) -> 99,
            1,
            1,
            EffectType.HEALING,
            Recipient.ACTOR
        )
    ));
    public static final Item RED_MUSHROOM = register(new ItemDefinition(
        ItemConstants.RED_MUSHROOM_ID,
        ItemConstants.RED_MUSHROOM_NAME,
        3,
        99,
        false,
        new Effect()
        .addEffect(
            (a, r) -> 5,
            3,
            1,
            EffectType.DAMAGE,
            Recipient.TARGET
        )
    ));
    
    public static final Item DARK_SWORD = register(
        new EquipmentDefinition(
            "22",
            "dark sword",
            EquipmentSlot.WEAPON,
            new ArrayList<>(
                List.of(2,2)
            ),
            new BonusStats(
                5,
                2,
                3
            ),
            new Effect()
            .addEffect(
                (a, r) -> 0,
                1,
                1,
                EffectType.EQUIPMENT,
                Recipient.ACTOR
            )
        )
    );
    public static final Item DOMINATOR = register(
        new EquipmentDefinition(
            "32767",
            "dominator",
            EquipmentSlot.WEAPON,
            new ArrayList<>(
                List.of(99, 99)
            ),
            new BonusStats(
                999,
                999,
                999
            ),
            new Effect()
        )
    );
    private static Item register(Item def) {
        if(ITEM_TEMPLATE.containsKey(def.id())) {
            // 重复注册检测
            throw new IllegalArgumentException("Duplicate item: " + def.id());
        }
        // 按id加入
        // 若是独立物品
        switch (def) {
            case ItemDefinition itemDef -> ITEM_TEMPLATE.put(itemDef.id(), itemDef);
            case EquipmentDefinition equipmentDef -> ITEM_TEMPLATE.put(equipmentDef.id(), equipmentDef);
        }
        // ITEM_TEMPLATE.put(def.id(), def);
        return def;
    }
    // 用id获取
    public static Item getById(String id) {
        if(id == null || id.equals("")) {
            throw new IllegalArgumentException("Invalid id: Items.getById;");
        }
        Item item = ITEM_TEMPLATE.get(id);
        if(item != null) {
            return item;
        }
        // item 注册检测
        throw new IllegalArgumentException("Unregistered item.");
    }
    
}