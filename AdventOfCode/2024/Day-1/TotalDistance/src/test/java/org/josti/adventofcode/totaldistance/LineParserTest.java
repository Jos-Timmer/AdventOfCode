package org.josti.adventofcode.totaldistance;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Unit test for LineParser.
 */
class LineParserTest
{
    private LineParser sutParser;

    @BeforeEach
    public void setUp() {
        sutParser = new LineParser();
    }

    @DisplayName("Should parse valid lines")
    @ParameterizedTest(name = "{index} => line = \"{0}\"")
    @MethodSource("validLineProvider")
    void testParseValidLines(final String line, final int first, final int second) {

        // Arrange
        IntPair expected = new IntPair(first, second);

        // Act
        IntPair pair = sutParser.parseLine(line);

        // Assert
        assertEquals(expected, pair);
    }

    private static Stream<Arguments> validLineProvider() {
        return Stream.of(
                Arguments.of("3 4", 3, 4),
                Arguments.of("53 43", 53, 43),
                Arguments.of("14832   78161", 14832, 78161)
        );
    }

    @DisplayName("Should throw exception because of invalid lines")
    @ParameterizedTest(name = "{index} => line = \"{0}\"")
    @MethodSource("invalidLineProvider")
    void testParseInvalidLines(final String line) {

        // Arrange
        String expected = "Input line not valid: \"" + line + "\"";

        // Act and Assert
        IllegalArgumentException thrown = assertThrows(
                IllegalArgumentException.class,
                () -> sutParser.parseLine(line));

        assertEquals(expected, thrown.getMessage());
    }

    private static Stream<Arguments> invalidLineProvider() {
        return Stream.of(
                Arguments.of(""),
                Arguments.of("      "),
                Arguments.of("4"),
                Arguments.of("a    4  "),
                Arguments.of("4      ach"),
                Arguments.of(" brak    gebak")
        );
    }
}