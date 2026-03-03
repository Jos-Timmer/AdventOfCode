package org.josti.adventofcode.totaldistance;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class LocationIdsParserTest {

    public static Stream<Arguments> invalidLineProvider() {
        return Stream.of(
                Arguments.of(new ArrayList<>(), new ArrayList<>(), new ArrayList<>()),
                Arguments.of(new ArrayList<>(Arrays.asList("3 4", "5 6", "7 8")),
                             new ArrayList<>(Arrays.asList(3, 5, 7)),
                             new ArrayList<>(Arrays.asList(4, 6, 8)))
        );
    }

    @Test
    void testParse() {

        // Arrange
        List<String> locationIds = new ArrayList<>();
        LineParser lineParser = mock(LineParser.class);
        LocationIdsParser sutParser = new LocationIdsParser(lineParser);
        IntegerListPair expected = new IntegerListPair(new ArrayList<>(), new ArrayList<>());

        // Act
        IntegerListPair result = sutParser.parse(locationIds);

        // Assert
        verifyNoInteractions(lineParser);
        assertEquals(expected, result);
    }

    @Test
    void testParseValidInput() {

        // Arrange
        List<String> locationIds = List.of("3  4", "4  3");
        LineParser lineParser = mock(LineParser.class);
        when(lineParser.parseLine("3  4")).thenReturn(new IntPair(3, 4));
        when(lineParser.parseLine("4  3")).thenReturn(new IntPair(4, 3));

        LocationIdsParser sutParser = new LocationIdsParser(lineParser);
        IntegerListPair expected = new IntegerListPair(List.of(3, 4), List.of(4, 3));

        // Act
        IntegerListPair locationIdList = sutParser.parse(locationIds);

        // Assert
        verify(lineParser).parseLine("3  4");
        verify(lineParser).parseLine("4  3");
        verifyNoMoreInteractions(lineParser);
        assertEquals(expected, locationIdList);
    }

    @ParameterizedTest
    @MethodSource("invalidLineProvider")
    void testParseValidInputs(List<String> locationIds, List<Integer> left, List<Integer> right) {

        // Arrange
        LineParser lineParser = mock(LineParser.class);
        LocationIdsParser sutParser = new LocationIdsParser(lineParser);
        Iterator<Integer> leftIterator = left.iterator();
        Iterator<Integer> rightIterator = right.iterator();

        for (String locationId : locationIds) {
            when(lineParser.parseLine(locationId)).thenReturn(new IntPair(leftIterator.next(), rightIterator.next()));
        }

        // Act
        IntegerListPair result = sutParser.parse(locationIds);

        // Assert
        for (String locationId : locationIds) {
            verify(lineParser).parseLine(locationId);
        }
        verifyNoMoreInteractions(lineParser);
        assertEquals(new IntegerListPair(left, right), result);
    }
}
