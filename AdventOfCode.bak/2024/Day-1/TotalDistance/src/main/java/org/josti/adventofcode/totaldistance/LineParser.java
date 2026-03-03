package org.josti.adventofcode.totaldistance;

public class LineParser
{
    private static final String INVALID_INPUT_LINE = "Input line not valid: \"";

    public IntPair parseLine(final String line) {

        if (line.isBlank()) {
            throw new IllegalArgumentException(INVALID_INPUT_LINE + line + "\"");
        }

        String[] lineParts = line.split("\\s+");

        if (lineParts.length != 2) {
            throw new IllegalArgumentException(INVALID_INPUT_LINE + line + "\"");
        }

        try {
            return new IntPair(Integer.parseInt(lineParts[0]), Integer.parseInt(lineParts[1]));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(INVALID_INPUT_LINE + line + "\"");
        }
    }
}