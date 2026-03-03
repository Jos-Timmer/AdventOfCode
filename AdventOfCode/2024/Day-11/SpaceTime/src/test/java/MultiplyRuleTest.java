import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MultiplyRuleTest {

    public static Stream<Arguments> StonesProvider() {

        return Stream.of(
                Arguments.of(new Stone(0), new ArrayList<>(List.of(new Stone(0)))),
                Arguments.of(new Stone(2), new ArrayList<>(List.of(new Stone(2 * 2024 )))),
                Arguments.of(new Stone(4), new ArrayList<>(List.of(new Stone(4 * 2024 ))))
        );
    }

    @ParameterizedTest(name = "{index} => Stones = \"{0}\"")
    @MethodSource("StonesProvider")
    void testMultiplyRule(Stone stone, List<Stone> expected) {

        // Arrange
        Rule rule = new MultiplyRule();

        // Act
        List<Stone> stones = rule.process(stone);

        // Assert
        assertEquals(expected, stones);
    }
}
