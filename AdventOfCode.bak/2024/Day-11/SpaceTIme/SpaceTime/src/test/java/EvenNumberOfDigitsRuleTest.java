import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class EvenNumberOfDigitsRuleTest {

    public static Stream<Arguments> StonesProvider() {

        return Stream.of(
                Arguments.of(new Stone(0), new ArrayList<>()),
                Arguments.of(new Stone(345), new ArrayList<>()),
                Arguments.of(new Stone(4367), new ArrayList<>(List.of(new Stone(43), new Stone(67)))),
                Arguments.of(new Stone (456034), new ArrayList<>(List.of(new Stone(456), new Stone(34))))
        );
    }

        @ParameterizedTest(name = "{index} => Stones = \"{0}\"")
        @MethodSource("StonesProvider")
    void evenNumberOfDigitsTest(Stone stone, List<Stone> expected) {

        // Arrange
        Rule rule = new EvenNumberOfDigitsRule();

        // Act
        List<Stone> stones = rule.process(stone);

        // Assert
        assertEquals(expected, stones);
    }
}
