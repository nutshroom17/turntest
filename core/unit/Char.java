package unit;

import asset.definition.ActionDefinition;
import entity.data.EntitySnapshot;
import unit.UnitInfo.UnitSnapshot;

public class Char extends Unit {

    public Char(String name, UnitPreset preset) {
        super(name, preset);
        // 牌库初始化
    }

    public void onTurnStart(){
        // 精力回满
        // 抽牌
    }

    public void onBattleStart() {

    }

    public void onTurnEnd(){};

    public ActionDefinition selectCard(){
        return null;
    }

    public UnitSnapshot takeSnapshot(){
        return new UnitSnapshot(
            
        );
    }
}