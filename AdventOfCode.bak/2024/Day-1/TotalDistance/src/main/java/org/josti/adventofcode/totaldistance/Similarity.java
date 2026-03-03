package org.josti.adventofcode.totaldistance;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class Similarity {

    public static void main(String[] args) {

        if (args.length < 1) {
            System.out.println("Usage: java Similarity <filename>");
            return;
        }

        String filename = args[0];
        Path filePath = Paths.get(filename);

        try {
            List<String> lines = Files.readAllLines(filePath);
            LineParser lineParser = new LineParser();
            LocationIdsParser locationParser = new LocationIdsParser(lineParser);
            int similarity = new SimilarityCalculator(locationParser).calculateSimilarity(lines);

            System.out.println(similarity);

        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }
}
