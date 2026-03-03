package org.josti.adventofcode.totaldistance;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import static java.lang.Math.abs;

public class SimilarityCalculator {

    private LocationIdsParser parser;

    public SimilarityCalculator(LocationIdsParser parser) {
        this.parser = parser;
    }

    public int calculateSimilarity(final List<String> lines) {

        IntegerListPair locations = parser.parse(lines);

        if ((locations.left().size() != locations.right().size())) {
            throw new AssertionError("Invalid input, integer lists size not equal.");
        }

        locations.left().sort(Integer::compareTo);
        locations.right().sort(Integer::compareTo);

        return calculateDistance(locations);
    }

    private int calculateDistance(IntegerListPair locations) {

        int similarity = 0;
        Iterator<Integer> leftIterator = locations.left().iterator();

        while (leftIterator.hasNext()) {
            int leftLocation = leftIterator.next();
            similarity += Collections.frequency(locations.right(), leftLocation) * leftLocation;
        }

        return similarity;
    }
}
