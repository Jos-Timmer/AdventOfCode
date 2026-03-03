package nl.timmer.jos.aoc;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.ThreadContext;

import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * Hello world!
 *
 */
public class SignalStrengthCalculator
{
    private static final Logger logger = LogManager.getLogger(SignalStrengthCalculator.class);

    private List<Cycle> cycles = new ArrayList<>();

    public List<Cycle> getCycles() {
        return cycles;
    }

    public void nope() {

        logger.debug("Nope instruction");
        addCycle();
    }

    private void addCycle() {
        Cycle cycle;

        if (cycles.isEmpty()) {
           cycle = new Cycle(1, 1);
        } else {
            cycle = new Cycle(cycles.getLast().cycle() + 1, cycles.getLast().x());
        }
        cycles.add(cycle);
    }

    public void addX(long i) {

        ThreadContext.put("X", String.valueOf(i));
        try {
            logger.info("addX instruction");
        } finally {
            ThreadContext.remove("X");
        }

        addCycle();
        addCycle(i);
    }

    private void addCycle(final long strength) {

        Cycle cycle;
        if (cycles.isEmpty()) {
            cycle = new Cycle(1, 1);
        } else {
            cycle = new Cycle(cycles.getLast().cycle() + 1, cycles.getLast().x() + strength);
        }
        cycles.add(cycle);
    }

    public static void main( String[] args ) {
        SignalStrengthCalculator calculator = new SignalStrengthCalculator();

        try {
            URL resource = SignalStrengthCalculator.class.getClassLoader().getResource("input.txt");
            assert resource != null;
            List<String> instructions = Files.readAllLines(Paths.get(resource.toURI()));

            for (String instruction : instructions) {

                if (instruction.toLowerCase().startsWith("noop")) {
                    calculator.nope();
                } else if (instruction.toLowerCase().startsWith("addx")) {
                    int strength = Integer.parseInt(instruction.split(" ")[1]);
                    calculator.addX(strength);
                }
            }
        } catch (IOException | URISyntaxException e) {
            throw new IllegalArgumentException("Input file not found.");
        }

        int index = 20;
        long signalStrength = 0;

        while (index <= calculator.cycles.size()) {

            Cycle cycle = calculator.getCycles().get(index - 1);
            ThreadContext.put("Index", String.valueOf(index));
            ThreadContext.put("Cycle", String.valueOf(cycle.x()));
            ThreadContext.put("X", String.valueOf(cycle.cycle()));
            ThreadContext.put("CycleStrength", String.valueOf(cycle.getStrength()));
            try {
                logger.info("Cycle strength info");
            } finally {
                ThreadContext.remove("Index");
                ThreadContext.remove("Cycle");
                ThreadContext.remove("X");
                ThreadContext.remove("CycleStrength");
            }
            signalStrength += cycle.getStrength();
            index += 40;
        }

        logger.info("The signal strength = " + signalStrength);
    }
}
