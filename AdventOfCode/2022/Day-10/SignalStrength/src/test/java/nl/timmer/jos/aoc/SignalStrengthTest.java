package nl.timmer.jos.aoc;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SignalStrengthTest {

    @Test
    void testNope() {

        // Arrange
        SignalStrengthCalculator calculator = new SignalStrengthCalculator();

        // Act
        calculator.nope();

        // Assert
        assertEquals(1, calculator.getCycles().size());
        assertEquals(1, calculator.getCycles().getFirst().cycle());
        assertEquals(1, calculator.getCycles().getFirst().x());
    }

    @Test
    void testAddX() {

        // Arrange
        SignalStrengthCalculator calculator = new SignalStrengthCalculator();

        // Act
        calculator.addX(4);

        // Assert
        assertEquals(2, calculator.getCycles().size());
        assertEquals(1, calculator.getCycles().getFirst().cycle());
        assertEquals(1, calculator.getCycles().getFirst().x());
        assertEquals(1, calculator.getCycles().getFirst().getStrength());
        assertEquals(2, calculator.getCycles().getLast().cycle());
        assertEquals(5, calculator.getCycles().getLast().x());
        assertEquals(10, calculator.getCycles().getLast().getStrength());
    }
}
