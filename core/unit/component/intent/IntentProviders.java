package unit.component.intent;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.List;

import asset.action.Skills;
import asset.card.CardZone;
import asset.definition.SkillDefinition;
import console.ConsoleInput;
import unit.Unit;
import unit.component.deckcomponent.DeckComponent;

public class IntentProviders {
    private static ConsoleInput input = new ConsoleInput();

    public static final IntentProvider SELECT_CARD =
        (actor, count) -> {
            try{
                input.setName(actor.getName());
                DeckComponent deckComp = actor.findComponent(DeckComponent.class).orElse(null);
                // 若使用卡牌模式但无卡组组件，则跳过回合
                if(deckComp == null) return new EndTurnIntent();
                int index = input.selectCard(deckComp.deck().preview(CardZone.HAND));
                // 选 0 跳过
                if(index == -1) {
                    return new EndTurnIntent();
                }
                SkillDefinition selected = deckComp.deck().preview(CardZone.HAND, index);
                return new CardIntent(
                    selected,
                    index
                );
            } catch(IOException e) {
                throw new UncheckedIOException(e);
            }
        };

    public static final IntentProvider COMMON_ATTACK =
        (actor, count) -> {
            if (count >= 1) {
                return new EndTurnIntent();
            }
            return new DirectIntent(
                Skills.COMMON_ATTACK
            );
        };
}