package nl.timmer.jos.aoc;

public record Cycle (long cycle, long x) {

    public long getStrength() {
        return cycle * x;
    }
}
