import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class RulesProcessorTest {

    private static List<Stone> getList(int... numbers) {
        List<Stone> stones = new ArrayList<>();
        for(int number : numbers) {
            stones.add(new Stone(number));
        }
        return stones;
    }

    private static Stream<Arguments> StonesProvider() {

        return Stream.of(
                Arguments.of(new ArrayList<>(), new ArrayList<>()),
                Arguments.of(getList(0), getList(1)),
                Arguments.of(getList(43), getList(4, 3)),
                Arguments.of(getList(43, 0), getList(4, 3, 1)),
                Arguments.of(getList(0, 1, 10, 99, 999), getList(1, 2024, 1, 0, 9, 9, 2021976))
        );
    }

    @ParameterizedTest(name = "{index} => Stones = \"{0}\"")
    @MethodSource("StonesProvider")
    void processRulesTest(List<Stone> stones, List<Stone> expected) {

        // Arrange
        EqualsRule equalsRule = mock(EqualsRule.class);
        when(equalsRule.process(new Stone(0))).thenReturn(List.of(new Stone(1)));
        when(equalsRule.process(argThat(stone -> stone.number() > 0))).thenReturn(List.of());
        EvenNumberOfDigitsRule evenNumberOfDigitsRulesRuleRule = mock(EvenNumberOfDigitsRule.class);
        when(evenNumberOfDigitsRulesRuleRule.process(argThat(stone ->
                String.valueOf(stone.number()).length() % 2 == 0))).thenReturn(List.of(new Stone(4), new Stone(3)));
        MultiplyRule multiplyRule = mock(MultiplyRule.class);
        List<Rule> rules = List.of(equalsRule, evenNumberOfDigitsRulesRuleRule, multiplyRule);
        RulesProcessor processor = new RulesProcessor(rules);

        // Act
        List<Stone> result = processor.run(stones);

        // Assert
        assertEquals(expected, result);
    }
}
