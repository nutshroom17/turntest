package effect;

import java.util.ArrayList;
import java.util.List;

import combat.Result.EffectResult;
import unit.StatOperationType;
import unit.StatRequest;
import unit.UnitContext;
import unit.component.HealthComponent;
import unit.component.ShieldComponent;

public enum EffectType {
    DAMAGE(
        "damage",
        (unit, amount) -> {
            // 计算基础合法数值
            int damage = Math.max(amount, 0);
            // 判断是否有生命值属性
            HealthComponent health = unit.findComponent(HealthComponent.class).orElse(null);
            if(health == null) return List.of();
            // 计算护盾抵挡伤害
            int absorbed = unit.findComponent(ShieldComponent.class).map(shield -> shield.absorb(damage)).orElse(0);
            int lost = health.lose(damage - absorbed);
            return List.of(
                new StatRequest(
                    StatOperationType.DAMAGE,
                    amount
                ),
                new StatRequest(
                    StatOperationType.ABSORB_DAMAGE,
                    absorbed
                )
            );
        }
    ),

    HEALING(
        "healing",
        (unit, amount) -> unit.findComponent(HealthComponent.class)
        // Optional泛型函数接口map，支持返回任意数据型
        .map(
            health -> List.of(
                new StatRequest(
                    StatOperationType.HEAL,
                    health.heal(amount)
                )
            )
        ).orElseGet(List::of)
    ),

    GAIN_SHD(
        "gain shield",
        (unit, amount) -> unit.findComponent(ShieldComponent.class)
        .map(
            shield -> List.of(
                new StatRequest(
                    StatOperationType.GAIN_SHD,
                    shield.gain(amount)
                )
            )
        ).orElseGet(List::of)
    );

    private final String displayName;
    private final EffectOperation operation;

    EffectType(String displayName, EffectOperation operation) {
        this.displayName = displayName;
        this.operation = operation;
    }

    public String displayName() {
        return displayName;
    }

    public EffectOperation operation() {
        return operation;
    }
}