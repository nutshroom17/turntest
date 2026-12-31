package combat;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

import asset.definition.SkillDefinition;
import asset.definition.EquipmentDefinition;
import asset.definition.Item;
import asset.definition.ItemDefinition;
import asset.equipment.Equipment;
import asset.inventory.InventoryEntry;
import asset.item.ItemStack;
import entity.Entity;
import entity.sofia.Sofia;
import unit.Unit;
import unit.component.intent.CardIntent;
import unit.component.intent.DirectIntent;
import unit.component.intent.EndTurnIntent;
import unit.component.intent.SkillIntent;
import combat.Result.*;
import effect.Effect;
import effect.EffectDefinition;
import effect.EffectInfo;

public class CombatSystem {
    private List<Unit> units;

    private List<Entity> entities;
    private int currentIndex = 0;
    private int round = 1;
    private CombatResolution resolution;
    private boolean win = false;
    private boolean defeat = false;
    private TurnPhase phase = TurnPhase.TURN_START;

    public CombatSystem(List<Entity> entities) {
        this.resolution = new CombatResolution();
        this.entities = entities;
        // 排除死亡个体
        this.entities = this.getActiveListOld();
        // 开局判断是否胜利
        updateOutcome();
    }

    public boolean isWin() {
        return win;
    }
    public boolean isDefeat() {
        return defeat;
    }

    // 每次判断游戏是否结束
    private void updateOutcome() {
        boolean playerAlive = false;
        boolean enemyAlive = false;
        for (Entity entity : entities) {
            if (entity.isDead()) {
                continue;
            }
            if ("player".equals(entity.getType())) {
                playerAlive = true;
            }
            if ("enemy".equals(entity.getType())) {
                enemyAlive = true;
            }
        }
        defeat = !playerAlive;
        win = playerAlive && !enemyAlive;
    }

    // 取出未死亡实体
    private List<Entity> getActiveListOld() {
        List<Entity> newList = new ArrayList<>(); 
        for(Entity e : entities) {
            if(!e.isDead()) {
                newList.add(e);
            }
        }
        return newList;
    }

    private List<Unit> getActiveList() {
        List<Unit> newList = new ArrayList<>(); 
        for(Unit u : units) {
            if(!u.isDead()) {
                newList.add(u);
            }
        }
        return newList;
    }

    // 实时行动对象
    private Entity getCurrentActorOld() {
        // 根据行动顺序下标取得行动者
        return entities.get(currentIndex);
    }

    private Unit getCurrentActor() {
        return units.get(currentIndex);
    }

    // 回合内推进（代替for循环）为下一轮取actor准备
    private void advanceTurn() {
        do {
            // 行动顺序下标推进一位
            currentIndex++;
            // 若回合完成，下标刷新并进行下回合
            if (currentIndex >= entities.size()) {
                currentIndex = 0;
                round++;
            }
        // 若下一个行动者死亡，则行动顺序下标再+1，跳过下一个行动者
        } while (entities.get(currentIndex).isDead());
    }

    /**
     * 1>通过下标逐个取得actor
     * 2>每次只取得一个结果
     */
    public CombatResult act() throws IOException {
        updateOutcome();
        // 每次战斗获得还活着的实体
        List<Entity> activeListOld = getActiveListOld();

        List<Unit> activeList = getActiveList();

        // 胜利或战败时无法combat
        if (win || defeat) {
            throw new IllegalStateException("Combat finished.");
        }
        CombatResult resultOld;
        // 根据下标取得行动者
        Entity actorOld = getCurrentActorOld();

        // 开始回合，行动者实行回合开始效果后进入技能选择
        Unit actor = getCurrentActor();
        actor.onTurnStart();
        phase = TurnPhase.SELECT_SKILL;

        // 索敌需要重新设计，初始传入所有目标，根据技能效果决定合不合法
        List<Entity> targets = actorOld.selectTargetFrom(activeListOld);
        SkillDefinition actionOld = actorOld.selectAction();
        // 根据activeList和action取得目标（通过action范围取得之机能未实现）
        resultOld = battleOld(actorOld, targets, actionOld);

        CombatResult result;
        SkillIntent intent = actor.selectSkill();
        // 意图为结束回合则结束
        if(intent.getClass().equals(EndTurnIntent.class)) {
            
        }
        switch (intent) {
            case CardIntent card -> {
                result = battle(actor, activeList, card.skill());
            }
            case DirectIntent direct -> {
                direct.skill();
            }
            case EndTurnIntent end -> {
                phase = TurnPhase.TURN_END;
            }
        };
        // 每次行动更新游戏状态
        updateOutcome();

        if (!win && !defeat && resultOld != null && phase == TurnPhase.TURN_END) {
            actorOld.advanceTurn();

            actor.onTurnEnd();
            advanceTurn();
            phase = TurnPhase.TURN_START;
        }
        return resultOld;
    }

    public CombatResult battleOld(Entity actor, List<Entity> targets, SkillDefinition action) {
        if(action == null) {
            return new CombatResult(
                "skip",
                actor.takeSnapshot(),
                List.of(),
                List.of(),
                List.of()
            );
        }
        return resolution.resolve(actor, targets, action.actionEffect(), action.name());
    }

    public CombatResult battle(Unit actor, List<Unit> targets, SkillDefinition action) {
        // return resolution.resolve(actor, targets, action.actionEffect(), action.name());
        return null;
    }

    // public CombatResult useItem(Entity actor, List<Entity> targets, InventoryEntry entry) {
    //     return resolution.resolve(actor, targets, entry);
    // }

    public int getRound() {
        return round;
    }
}