package unit.component.deckcomponent;

import java.util.ArrayList;
import java.util.List;

import asset.card.CardZone;
import asset.card.Deck;
import asset.card.DeckContext;
import asset.card.DeckOperation;
import asset.card.DeckRule;
import asset.card.Decks;
import asset.definition.ActionDefinition;
import unit.UnitComponent;
import unit.UnitContext;
import unit.UnitPreset;

public class DeckComponent implements UnitComponent {
    private final Deck deck;
    private List<ActionDefinition> basicDeck;
    private DeckOperation whenBattleStarted;
    private int drawable;
    private List<ActionDefinition> endDeck;
    private List<DeckContext> contexts;

    public DeckComponent() {
        this.deck = new Deck();
        this.whenBattleStarted = DeckRule.DRAW(3);
        this.drawable = 2;
    }

    @Override
    public List<? extends UnitContext> onBattleStart() {
        // 暂定
        buildDeck(Decks.STANTARD);
        //
        deck.initialize(basicDeck);
        return deck.executeAtomically(whenBattleStarted);
    }
    @Override
    public List<? extends UnitContext> onTurnStart() {
        return deck.executeAtomically(DeckRule.DRAW(drawable));
    }
    @Override
    public List<? extends UnitContext> onTurnEnd() {
        return List.of();
    }
    @Override
    public List<? extends UnitContext> onBattleEnd() {
        endDeck = deck.dispose();
        return List.of();
    }

    public List<? extends UnitContext> addCard(ActionDefinition card) {
        return deck.executeAtomically(DeckRule.ADD_TO_DRAW_PILE(card));
    }

    public void buildDeck(List<ActionDefinition> cards) {
        basicDeck = cards;
    }

    public void setDrawable(int drawable) {
        this.drawable = drawable;
    }

    public List<ActionDefinition> endDeck() {
        return endDeck;
    }

    public Deck deck() {
        return deck;
    }
}