package asset.equipment;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import asset.definition.EquipmentDefinition;
import asset.equipment.Equipment.EquipmentSlot;
import effect.Effect;
import effect.Effect.EffectType;
import effect.Effect.Recipient;
import entity.sofia.BonusStats;

import java.util.HashMap;

public class Equipments {
    public static final Map<String, EquipmentDefinition> EQUIP_TEMPLATE = new HashMap<>();
    public Equipments() {}

    public static final EquipmentDefinition WOOD_STAFF = register(
        new EquipmentDefinition(
            "wood_staff",
            "wood staff",
            EquipmentSlot.WEAPON,
            new ArrayList<>(
                List.of(2)
            ),
            new BonusStats(
                0,
                2,
                2
            ),
            new Effect()
        )
    );

    public static final EquipmentDefinition COMMON_WITCH_HAT = register(
        new EquipmentDefinition(
            "common_witch_hat",
            "common witch hat",
            EquipmentSlot.HEAD,
            new ArrayList<>(
                List.of(2)
            ),
            new BonusStats(
                3,
                0,
                1
            ),
            new Effect()
        )
    );
    
    public static final EquipmentDefinition DARK_SWORD = register(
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
        )
    );

    public static final EquipmentDefinition DOMINATOR = register(
        new EquipmentDefinition(
            "32767",
            "dominator",
            EquipmentSlot.WEAPON,
            new ArrayList<>(
                List.of(99)
            ),
            new BonusStats(
                999,
                999,
                999
            ),
            new Effect()
            .addEffect(
                (a, r) -> 999,
                1,
                1,
                EffectType.HEALING,
                Recipient.ACTOR
            )
        )
    );
    private static EquipmentDefinition register(EquipmentDefinition definition) {
        if(EQUIP_TEMPLATE.containsKey(definition.id())) {
            throw new IllegalArgumentException("Duplicate action: " + definition.id());
        }
        EQUIP_TEMPLATE.put(definition.id(), definition);
        return definition;
    }

    public static EquipmentDefinition getById(String id) {
        if(id == null || id.equals("")) {
            throw new IllegalArgumentException("Invalid id: Equipments.getById;");
        }
        EquipmentDefinition definition = EQUIP_TEMPLATE.get(id);
        if(definition == null) {
            throw new IllegalArgumentException("Unregistered equipment.");
        }
        return definition;
    }
}