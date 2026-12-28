package asset.card;

import java.util.ArrayList;
import java.util.List;

import asset.action.Actions;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

public class DeckRuleTest {

    @Test
    @DisplayName("抽3张牌")
    void drawThreeCards() {
        Deck deck = new Deck();

        deck.initialize(new ArrayList<>(List.of(
            Actions.COMMON_ATTACK,
            Actions.COMMON_ATTACK,
            Actions.COMMON_ATTACK,
            Actions.COMMON_ATTACK,
            Actions.COMMON_ATTACK,
            Actions.COMMON_ATTACK,
            Actions.COMMON_ATTACK,
            Actions.COMMON_ATTACK,
            Actions.COMMON_ATTACK,
            Actions.COMMON_ATTACK,
            Actions.COMMON_ATTACK,
            Actions.COMMON_ATTACK
        )));

        var result = deck.execute(DeckRule.DRAW(3));
        // 返回值
        assertEquals(3, result.size());
        // 手牌数
        assertEquals(3, deck.getSize(CardZone.HAND));
        // 牌山数量
        assertEquals(9, deck.getSize(CardZone.DRAW_PILE));
        // 弃牌堆
        assertEquals(0, deck.getSize(CardZone.DISCARD));
    }

    // 异常测试
    @Test
    @DisplayName("负数数值测试")
    void negativeDrawCountShouldThrow() {
        IllegalArgumentException exception = 
            assertThrows(
                IllegalArgumentException.class,
                () -> DeckRule.DRAW(-1)
            );
        assertEquals(
            "Invalid draw count.",
            exception.getMessage()
        );
    }

    @Test
    @DisplayName("弃牌测试")
    void discardCards() {
        Deck deck = new Deck();

        deck.initialize(new ArrayList<>(List.of(
            Actions.COMMON_ATTACK,
            Actions.COMMON_ATTACK,
            Actions.COMMON_ATTACK,
            Actions.COMMON_ATTACK,
            Actions.COMMON_ATTACK
        )));

        var result = deck.execute(DeckRule.DRAW(3).andThen(DeckRule.DISCARD(2)));
        // 返回值
        assertEquals(5, result.size());
        // 手牌数
        assertEquals(1, deck.getSize(CardZone.HAND));
        // 牌山数量
        assertEquals(2, deck.getSize(CardZone.DRAW_PILE));
        // 弃牌堆
        assertEquals(2, deck.getSize(CardZone.DISCARD));
    }

    @Test
    @DisplayName("弃牌数大于牌库数")
    void discardMoreThanAvailableCardsShouldThrow() {
        Deck deck = new Deck();

        deck.initialize(new ArrayList<>(List.of(
            Actions.COMMON_ATTACK,
            Actions.COMMON_ATTACK,
            Actions.COMMON_ATTACK,
            Actions.COMMON_ATTACK,
            Actions.COMMON_ATTACK
        )));

        // 异常（部分成功）
        assertThrows(
                IllegalArgumentException.class,
                () -> deck.execute(DeckRule.DRAW(3).andThen(DeckRule.DISCARD_AT(2,2)))
            );
        // 手牌数
        assertEquals(3, deck.getSize(CardZone.HAND));
        // 牌山数量
        assertEquals(2, deck.getSize(CardZone.DRAW_PILE));
        // 弃牌堆
        assertEquals(0, deck.getSize(CardZone.DISCARD));
    }

    @Test
    @DisplayName("抽牌数大于牌库数")
    void drawMoreThanAvailableCards() {
        Deck deck = new Deck();

        deck.initialize(new ArrayList<>(List.of(
            Actions.COMMON_ATTACK,
            Actions.COMMON_ATTACK
        )));

        var result = deck.execute(DeckRule.DRAW(3));
        // 返回值
        assertEquals(2, result.size());
        // 手牌数
        assertEquals(2, deck.getSize(CardZone.HAND));
        // 牌山数量
        assertEquals(0, deck.getSize(CardZone.DRAW_PILE));
        // 弃牌堆
        assertEquals(0, deck.getSize(CardZone.DISCARD));
    }

    // 副本模式测试
    @Test
    @DisplayName("不允许部分成功")
    void transactionTest() {
        Deck deck = new Deck();

        deck.initialize(new ArrayList<>(List.of(
            Actions.COMMON_ATTACK,
            Actions.COMMON_ATTACK,
            Actions.COMMON_ATTACK,
            Actions.COMMON_ATTACK
        )));

        // var result = deck.execute(DeckRule.DRAW(1).andThen(DeckRule.DISCARD_AT(0, 2)));
        assertThrows(IllegalArgumentException.class, () -> deck.executeAtomically(DeckRule.DRAW(1).andThen(DeckRule.DISCARD_AT(0, 2))));
        // 返回值
        // assertEquals(2, result.size());
        // 手牌数
        assertEquals(0, deck.getSize(CardZone.HAND));
        // 牌山数量
        assertEquals(4, deck.getSize(CardZone.DRAW_PILE));
        // 弃牌堆
        assertEquals(0, deck.getSize(CardZone.DISCARD));
    }

    @Test
    @DisplayName("弃最后2张牌")
    void discardCardsLast2() {
        Deck deck = new Deck();

        deck.initialize(new ArrayList<>(List.of(
            Actions.COMMON_ATTACK,
            Actions.COMMON_ATTACK,
            Actions.COMMON_ATTACK,
            Actions.EMPTY,
            Actions.COMMON_ATTACK
        )));

        var result = deck.execute(DeckRule.DRAW(5).andThen(DeckRule.DISCARD_LAST(2)));
        // 返回值
        assertEquals(7, result.size());
        // 手牌数
        assertEquals(3, deck.getSize(CardZone.HAND));
        // 牌山数量
        assertEquals(0, deck.getSize(CardZone.DRAW_PILE));
        // 弃牌堆
        assertEquals(2, deck.getSize(CardZone.DISCARD));
                // 流程检测
        assertEquals(List.of(
            new DeckContext(CardZone.DRAW_PILE, CardZone.HAND, Actions.COMMON_ATTACK),
            new DeckContext(CardZone.DRAW_PILE, CardZone.HAND, Actions.COMMON_ATTACK),
            new DeckContext(CardZone.DRAW_PILE, CardZone.HAND, Actions.COMMON_ATTACK),
            new DeckContext(CardZone.DRAW_PILE, CardZone.HAND, Actions.EMPTY),
            new DeckContext(CardZone.DRAW_PILE, CardZone.HAND, Actions.COMMON_ATTACK),

            new DeckContext(CardZone.HAND, CardZone.DISCARD, Actions.EMPTY),
            new DeckContext(CardZone.HAND, CardZone.DISCARD, Actions.COMMON_ATTACK)
        ), result);
    }

    @Test
    @DisplayName("弃最后5张牌")
    void discardCardsLast5() {
        Deck deck = new Deck();

        deck.initialize(new ArrayList<>(List.of(
            Actions.COMMON_ATTACK,
            Actions.COMMON_ATTACK,
            Actions.COMMON_ATTACK,
            Actions.EMPTY,
            Actions.COMMON_ATTACK
        )));

        var result = deck.execute(DeckRule.DRAW(5).andThen(DeckRule.DISCARD_LAST(5)));
        // 返回值
        assertEquals(10, result.size());
        // 手牌数
        assertEquals(0, deck.getSize(CardZone.HAND));
        // 牌山数量
        assertEquals(0, deck.getSize(CardZone.DRAW_PILE));
        // 弃牌堆
        assertEquals(5, deck.getSize(CardZone.DISCARD));
    }

    @Test
    @DisplayName("弃最后0张牌")
    void discardCardsLast0() {
        Deck deck = new Deck();

        deck.initialize(new ArrayList<>(List.of(
            Actions.COMMON_ATTACK,
            Actions.COMMON_ATTACK,
            Actions.COMMON_ATTACK,
            Actions.EMPTY,
            Actions.COMMON_ATTACK
        )));

        var result = deck.execute(DeckRule.DISCARD_LAST(0));
        // 返回值
        assertEquals(0, result.size());
        // 手牌数
        assertEquals(0, deck.getSize(CardZone.HAND));
        // 牌山数量
        assertEquals(5, deck.getSize(CardZone.DRAW_PILE));
        // 弃牌堆
        assertEquals(0, deck.getSize(CardZone.DISCARD));
    }

    @Test
    @DisplayName("牌组轮替")
    void recycle() {
        Deck deck = new Deck();

        deck.initialize(new ArrayList<>(List.of(
            Actions.COMMON_ATTACK,
            Actions.COMMON_ATTACK,
            Actions.COMMON_ATTACK,
            Actions.EMPTY
        )));

        var result = deck.execute(
            DeckRule.DRAW(3)
            .andThen(DeckRule.DISCARD(3))
            .andThen(DeckRule.DRAW(3))
        );
        // 返回值
        assertEquals(12, result.size());
        // 手牌数
        assertEquals(3, deck.getSize(CardZone.HAND));
        // 牌山数量
        assertEquals(1, deck.getSize(CardZone.DRAW_PILE));
        // 弃牌堆
        assertEquals(0, deck.getSize(CardZone.DISCARD));
        // 流程检测
        assertEquals(List.of(
            new DeckContext(CardZone.DRAW_PILE, CardZone.HAND, Actions.COMMON_ATTACK),
            new DeckContext(CardZone.DRAW_PILE, CardZone.HAND, Actions.COMMON_ATTACK),
            new DeckContext(CardZone.DRAW_PILE, CardZone.HAND, Actions.COMMON_ATTACK),

            new DeckContext(CardZone.HAND, CardZone.DISCARD, Actions.COMMON_ATTACK),
            new DeckContext(CardZone.HAND, CardZone.DISCARD, Actions.COMMON_ATTACK),
            new DeckContext(CardZone.HAND, CardZone.DISCARD, Actions.COMMON_ATTACK),

            new DeckContext(CardZone.DRAW_PILE, CardZone.HAND, Actions.EMPTY),

            new DeckContext(CardZone.DISCARD, CardZone.DRAW_PILE, Actions.COMMON_ATTACK),
            new DeckContext(CardZone.DISCARD, CardZone.DRAW_PILE, Actions.COMMON_ATTACK),
            new DeckContext(CardZone.DISCARD, CardZone.DRAW_PILE, Actions.COMMON_ATTACK),

            new DeckContext(CardZone.DRAW_PILE, CardZone.HAND, Actions.COMMON_ATTACK),
            new DeckContext(CardZone.DRAW_PILE, CardZone.HAND, Actions.COMMON_ATTACK)
        ), result);
    }
}

/*
    assertEquals(expected, actual)	判断是否相等
    assertNotEquals(expected, actual)	判断是否不相等
    assertTrue(condition)	判断是否为 true
    assertFalse(condition)	判断是否为 false
    assertNull(object)	判断是否为 null
    assertNotNull(object)	判断是否非 null
    assertSame(a, b)	判断是否为同一个对象
    assertThrows(type, executable)	判断是否抛出指定异常
    assertDoesNotThrow(executable)	判断是否没有抛出异常
 */

/*
    @Test	标记测试方法
    @BeforeEach	每个测试执行前
    @AfterEach	每个测试执行后
    @BeforeAll	整个测试类执行前一次
    @AfterAll	整个测试类执行后一次
    @Disabled	暂时跳过测试
    @DisplayName	自定义测试显示名称
*/