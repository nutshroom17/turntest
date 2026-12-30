package unit.component.skiilselector;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.List;

import asset.action.Actions;
import asset.card.CardZone;
import asset.definition.ActionDefinition;
import console.ConsoleInput;
import unit.Unit;
import unit.component.deckcomponent.DeckComponent;

public class SkillSelectors {
    private static ConsoleInput input = new ConsoleInput();

    public static final SkillSelector SELECT_CARD =
        actor -> {
            try{
                input.setName(actor.getName());
                DeckComponent deckComp = actor.findComponent(DeckComponent.class).orElse(null);
                // 若使用卡牌模式但无卡组组件，则跳过回合
                if(deckComp == null) return new EndTurn();
                int index = input.selectCard(deckComp.deck().preview(CardZone.HAND));
                ActionDefinition selected = deckComp.deck().preview(CardZone.HAND, index);
                return new CardSelection(
                    selected,
                    index
                );
            } catch(IOException e) {
                throw new UncheckedIOException(e);
            }
        };

    public static final SkillSelector COMMON_ATTACK = actor -> {
        return new DirectSelection(
            Actions.COMMON_ATTACK
        );
    };
}