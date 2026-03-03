package nl.timmer.jos.aoc;

import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class Dial {

    private int pointer = 50;

    private int zeroCounter = 0;

    public int parseRotation(String rotationLine) {

        int rotation = Integer.parseInt(rotationLine.substring(1));

        if (rotationLine.trim().startsWith("L")) {
            rotation = -rotation;
        } else if (!rotationLine.trim().startsWith("R")) {
            throw new IllegalArgumentException("Invalid rotation line");
        }

        return rotation;
    }

    public int rotate(int rotation) {

        for (int round = 1; round <= Math.abs(rotation); round++) {

            pointer += rotation > 0 ? 1 : -1;

            if (pointer == 100) {
                pointer = 0;
            }

            if (pointer == 0) {
                zeroCounter++;
            }

            if (pointer < 0) {
                pointer = 99;
            }
        }
        return pointer;
    }

    public int zeros() {
        return zeroCounter;
    }

    public static void main(String[] args) {

        Dial dial = new Dial();

        try {
            URL resource = Dial.class.getClassLoader().getResource("input.txt");
            assert resource != null;
            List<String> rotationLines = Files.readAllLines(Paths.get(resource.toURI()));

            for (String rotationLine : rotationLines) {
                System.out.print(dial.pointer + " + ");
                int rotation = dial.parseRotation(rotationLine);
                System.out.print(rotationLine + " = ");

                dial.rotate(rotation);

                System.out.println(dial.pointer + ", zeros = " + dial.zeroCounter);
            }



        } catch (IOException | URISyntaxException e) {
            throw new IllegalArgumentException("Input file not found.");
        }

        System.out.println("The number of zeros = " + dial.zeros());
    }

    private void calculateTimeLines(final Dial dial) {

        LifeTimeCounter counter = new LifeTimeCounter(dial);
    }
}
