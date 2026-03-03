package nl.timmer.jos.aoc;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class IdValidatorTest {

    public static Stream<Arguments> IdProviderTwice() {
        return Stream.of(
                Arguments.of("11-22", 33),
                Arguments.of("95-115", 99),
                Arguments.of("998-1012", 1010),
                Arguments.of("1188511880-1188511890", 1188511885),
                Arguments.of("222220-222224", 222222),
                Arguments.of("1698522-1698528", 0),
                Arguments.of("446443-446449", 446446),
                Arguments.of("38593856-38593862", 38593859)
        );
    }

    public static Stream<Arguments> IdProviderMultiple() {
        return Stream.of(
                Arguments.of("11-22", 33),
                Arguments.of("95-115", 210),
                Arguments.of("998-1012", 2009),
                Arguments.of("1188511880-1188511890", 1188511885),
                Arguments.of("222220-222224", 222222),
                Arguments.of("1698522-1698528", 0),
                Arguments.of("446443-446449", 446446),
                Arguments.of("38593856-38593862", 38593859),
                Arguments.of("565653-565659", 565656),
                Arguments.of("824824821-824824827", 824824824),
                Arguments.of("2121212118-2121212124", 2121212121)
        );
    }

    @Test
    void testValidateNoInvalidIds() {

        // Arrange
        String idEntry = "0-9";
        IdValidator idValidator = new IdValidator();

        // Act
        long invalidIds = idValidator.validateTwice(idEntry);

        // Assert
        assertEquals(0, invalidIds);
    }

    @ParameterizedTest(name = "{index} => Id range = \"{0}\", expected sum = \"{1}\" ")
    @MethodSource("IdProviderTwice")
    void testValidateInvalidIdsTwice(final String idEntry, final long expected) {

        // Arrange
        IdValidator sut = new IdValidator();

        // Act
        long invalidIds = sut.validateTwice(idEntry);

        // Assert
        assertEquals(expected, invalidIds);
    }

    @ParameterizedTest(name = "{index} => Id range = \"{0}\", expected sum = \"{1}\" ")
    @MethodSource("IdProviderMultiple")
    void testValidateInvalidIdsMultiple(final String idEntry, final long expected) {

        // Arrange
        IdValidator sut = new IdValidator();

        // Act
        long invalidIds = sut.validateMultiple(idEntry);

        // Assert
        assertEquals(expected, invalidIds);
    }
}
