package unit.component.basicstats.health;

import java.util.List;

import effect.EffectOperation;
import unit.StatOperationType;
import unit.component.basicstats.StatContext;
import unit.component.basicstats.shield.Shield;

public class HealthEffects {

    public static final EffectOperation DAMAGE = (unit, amount) -> {
        // 计算基础合法数值
        int damage = Math.max(amount, 0);
        // 判断是否有生命值属性
        Health health = unit.findComponent(Health.class).orElse(null);
        if(health == null) return List.of();
        // 计算护盾抵挡伤害
        int absorbed = unit.findComponent(Shield.class).map(shield -> shield.absorb(damage)).orElse(0);
        int lost = health.lose(damage - absorbed);
        return List.of(
            new StatContext(
                StatOperationType.DAMAGE,
                damage
            ),
            new StatContext(
                StatOperationType.LOST_HP,
                lost
            ),
            new StatContext(
                StatOperationType.ABSORB_DAMAGE,
                absorbed
            )
        );
    };

    public static final EffectOperation HEALING = (unit, amount) -> unit.findComponent(Health.class)
        // Optional泛型方法map，支持返回任意数据型
        .map(
            health -> List.of(
                new StatContext(
                    StatOperationType.HEAL,
                    health.heal(amount)
                )
            )
        ).orElseGet(List::of);

}