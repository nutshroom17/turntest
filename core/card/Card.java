package card;

import java.util.ArrayList;
import java.util.List;

import action.Action;
import action.Effect;
import action.ActionEffect.EffectType;

public class Card {
    private String name;
    // 今后传入与Action不同的其他类以增加效果？或者直接改造Action？
    private Action action;
    // private int bonusHP;
    // private int bonusATK;
    // private int bomusSHD;
    public Card() {
        this.name = "no name"; 
    }

    public Card setAction(Action action) {
        this.name = action.name();
        this.action = action;
        // 作为插槽卡时为装备提升性能，暂时涉及到卡牌的其他属性，搁置
        // int countDMG = 0; // +1
        // int countHEAL = 0; //+2
        // int countSHD = 0; // +1
        // for(Effect effect : action.actionEffect().getEffects()) {
        //     switch (effect.type()) {
        //         case EffectType.DAMAGE -> countDMG++;
        //         case EffectType.HEALING -> countHEAL++;
        //         case EffectType.SHIELD_UP -> countSHD++;
        //     }
        // }
        return this;
    }
    public String getName() {
        return name;
    }
    public Action getAction() {
        return action;
    }
}