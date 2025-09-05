package org.josti.adventofcode.totaldistance;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class DistanceCalculatorTest {

    @Test
    void testCalculateDistance() {

        // Arrange
        int expected = 0;
        List<String> lines = new ArrayList<>();
        LocationIdsParser locationParser = mock(LocationIdsParser.class);
        when(locationParser.parse(anyList())).thenReturn(new IntegerListPair(new ArrayList<>(), new ArrayList<>()));
        DistanceCalculator sutCalculator = new DistanceCalculator(locationParser);

        // Act
        int result = sutCalculator.calculateDistance(lines);

        // Assert
        assertEquals(expected, result);
    }
}
