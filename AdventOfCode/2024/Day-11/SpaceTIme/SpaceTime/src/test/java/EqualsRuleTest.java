import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EqualsRuleTest {

    public static Stream<Arguments> StonesProvider() {

        return Stream.of(
                Arguments.of(new Stone(0), new ArrayList<>(List.of(new Stone(1)))),
                Arguments.of(new Stone(1), new ArrayList<>()),
                Arguments.of(new Stone(2), new ArrayList<>())
        );
    }

    @ParameterizedTest(name = "{index} => Stones = \"{0}\"")
    @MethodSource("StonesProvider")
    void equalsRuleTest(Stone stone, List<Stone> expected) {

        // Arrange
        Rule rule = new EqualsRule();

        // Act
        List<Stone> stones = rule.process(stone);

        // Assert
        assertEquals(expected, stones);
    }
}
