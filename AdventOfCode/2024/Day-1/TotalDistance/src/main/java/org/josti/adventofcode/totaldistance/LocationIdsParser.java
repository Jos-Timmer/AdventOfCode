package org.josti.adventofcode.totaldistance;

import java.util.ArrayList;
import java.util.List;

public class LocationIdsParser {

    private final LineParser lineParser;

    public LocationIdsParser(final LineParser lineParser) {
        this.lineParser = lineParser;
    }

    public IntegerListPair parse(Iterable<String> locationIdPairs) {

        List<Integer> left = new ArrayList<>();
        List<Integer> right = new ArrayList<>();

        for(String locationIdPair : locationIdPairs) {
            IntPair locationIds = lineParser.parseLine(locationIdPair);
            left.add(locationIds.first());
            right.add(locationIds.second());
        }

        return new IntegerListPair(left, right);
    }
}
