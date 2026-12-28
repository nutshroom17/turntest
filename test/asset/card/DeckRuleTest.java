package asset.card;

import java.util.ArrayList;
import java.util.List;

import asset.action.Actions;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

public class DeckRuleTest {
    // 异常测试
    @Test
    @DisplayName("ドロー3")
    void drawThreeCards() {
        Deck deck = new Deck();

        deck.initialize(new ArrayList<>(List.of(
            Actions.COMMON_ATTACK,
            Actions.HEAVY_ATTACK,
            Actions.SWEEP,
            Actions.HEALING
        )));

        var result = deck.execute(DeckRule.DRAW(3));
        // 返回值
        assertEquals(3, result.size());
        // 手牌数
        assertEquals(3, deck.getSize(CardZone.HAND));
        // 牌山数量
        assertEquals(1, deck.getSize(CardZone.DRAW_PILE));
        // 弃牌堆
        assertEquals(0, deck.getSize(CardZone.DISCARD));
    }

    // 异常测试
    @Test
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
    void drawExactlyRemainingCards() {
        Deck deck = new Deck();

        deck.initialize(new ArrayList<>(List.of(
            Actions.RAILGUN,
            Actions.RAILGUN,
            Actions.RAILGUN
        )));

        var result = deck.execute(DeckRule.DRAW(3));
        // 返回值
        assertEquals(3, result.size());
        // 手牌数
        assertEquals(3, deck.getSize(CardZone.HAND));
        // 牌山数量
        assertEquals(0, deck.getSize(CardZone.DRAW_PILE));
        // 弃牌堆
        assertEquals(0, deck.getSize(CardZone.DISCARD));
    }

    @Test
    void drawMoreThanAvailableCards() {
        Deck deck = new Deck();

        deck.initialize(new ArrayList<>(List.of(
            Actions.RAILGUN
        )));

        var result = deck.execute(DeckRule.DRAW(3));
        // 返回值
        assertEquals(1, result.size());
        // 手牌数
        assertEquals(1, deck.getSize(CardZone.HAND));
        // 牌山数量
        assertEquals(0, deck.getSize(CardZone.DRAW_PILE));
        // 弃牌堆
        assertEquals(0, deck.getSize(CardZone.DISCARD));
    }

    // 副本模式测试
    @Test
    void transactionTest() {
        Deck deck = new Deck();

        deck.initialize(new ArrayList<>(List.of(
            Actions.RAILGUN
        )));

        // var result = deck.execute(DeckRule.DRAW(1).andThen(DeckRule.DISCARD_AT(0, 2)));
        assertThrows(IllegalArgumentException.class, () -> deck.executeAtomically(DeckRule.DRAW(1).andThen(DeckRule.DISCARD_AT(0, 2))));
        // 返回值
        // assertEquals(2, result.size());
        // 手牌数
        assertEquals(0, deck.getSize(CardZone.HAND));
        // 牌山数量
        assertEquals(1, deck.getSize(CardZone.DRAW_PILE));
        // 弃牌堆
        assertEquals(0, deck.getSize(CardZone.DISCARD));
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