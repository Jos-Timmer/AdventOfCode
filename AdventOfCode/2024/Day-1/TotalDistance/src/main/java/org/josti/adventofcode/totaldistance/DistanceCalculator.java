package org.josti.adventofcode.totaldistance;

import java.util.Iterator;
import java.util.List;

import static java.lang.Math.abs;

public class DistanceCalculator {

    private final LocationIdsParser parser;

    public DistanceCalculator(LocationIdsParser parser){
        this.parser = parser;
    }

    public int calculateDistance(final List<String> lines) {

        IntegerListPair locations = parser.parse(lines);

        if ((locations.left().size() != locations.right().size())) {
            throw new AssertionError("Invalid input, integer lists size not equal.");
        }
        locations.left().sort(Integer::compareTo);
        locations.right().sort(Integer::compareTo);

        return calculateDistance(locations);
    }

    private int calculateDistance(IntegerListPair locations) {

        int totalDistance = 0;
        Iterator<Integer> leftIterator = locations.left().iterator();
        Iterator<Integer> rightIterator  = locations.right().iterator();
        while (leftIterator.hasNext()) {
            totalDistance += abs(leftIterator.next() - rightIterator.next());
        }

        return totalDistance;
    }
}
