package org.josti.adventofcode.totaldistance;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class SimilarityCalculatorTest {

    @Test
    void testCalculateSimilarity() {

        // Arrange
        List<String> lines = new ArrayList<>();
        int expected = 0;
        LocationIdsParser locationParser = mock(LocationIdsParser.class);
        when(locationParser.parse(anyList())).thenReturn(new IntegerListPair(new ArrayList<>(), new ArrayList<>()));
        SimilarityCalculator sutCalculator = new SimilarityCalculator(locationParser);

        // Act
        int result = sutCalculator.calculateSimilarity(lines);

        // Assert
        assertEquals(expected, result);
    }

    @Test
    void testCalculateSimilarityValidInput() {

        // Arrange
        List<String> lines = new ArrayList<>(List.of("3 4", "4 4, 5 2, 5 4"));
        int expected = 12;
        LocationIdsParser locationParser = mock(LocationIdsParser.class);
        when(locationParser.parse(lines)).thenReturn(new IntegerListPair(Arrays.asList(3, 4, 5, 5), Arrays.asList(4, 4, 2, 4)));
        SimilarityCalculator sutCalculator = new SimilarityCalculator(locationParser);

        // Act
        int result = sutCalculator.calculateSimilarity(lines);

        // Assert
        assertEquals(expected, result);
    }
}
