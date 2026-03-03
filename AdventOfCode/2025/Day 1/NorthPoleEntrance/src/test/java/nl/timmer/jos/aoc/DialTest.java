package nl.timmer.jos.aoc;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit test for Rotator.
 */
class DialTest {

    public static Stream<Arguments> RotationProvider() {
        return Stream.of(
                Arguments.of(-23, 27),
                Arguments.of(34, 84),
                Arguments.of(-65, 85),
                Arguments.of(76, 26)
        );
    }

    public static Stream<Arguments> RotationLineProvider() {
        return Stream.of(
                Arguments.of("L23", -23),
                Arguments.of("R34", 34)
        );
    }

    public static Stream<Arguments> ZeroProvider() {
        return Stream.of(
                Arguments.of(new String[] {"L23", "R34", "L61", "R76", "L24", "L52"}, 2),
                Arguments.of(new String[] {"L123", "R334", "L661", "R776", "L424", "L152"}, 24)
        );
    }

    @ParameterizedTest(name = "{index} => Rotation = \"{0}\"")
    @MethodSource("RotationLineProvider")
    void testParseRotation(final String rotationLine, final int expected) {

        // Arrange
        Dial sut = new Dial();

        // Act
        int rotation  = sut.parseRotation(rotationLine);

        // Assert
        assertEquals(expected, rotation);
    }

    @ParameterizedTest(name = "{index} => Rotation = \"{0}\"")
    @MethodSource("RotationProvider")
    void testRotate(final int rotation, final int expected) {

        // Arrange
        Dial sut = new Dial();

        // Act
        int pointer = sut.rotate(rotation);

        // Assert
        assertEquals(expected, pointer);
    }

    @ParameterizedTest(name = "{index} => Rotation = \"{0}\"")
    @MethodSource("ZeroProvider")
    void testZeroCounter(String[] rotations, int expected) {
        // Arrange
        Dial dial = new Dial();

        // Act
        for (String rotation : rotations ) {
            dial.rotate(dial.parseRotation(rotation));
        }

        int zeros = dial.zeros();

        // Assert
        assertEquals(expected, zeros);
    }
}
