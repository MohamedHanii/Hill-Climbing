package de.uni_passau.fim.se2.se.hillclimbing;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FitnessFunctionTest {

    private final FitnessFunction fitnessFunction = new FitnessFunction();

    @Test
    public void fitnessFunctionForOneSchedule() {
        List<List<Integer>> input = List.of(
                List.of(1, 2, 3, 4)
        );
        int result = fitnessFunction.calculateMakespan(input);
        assertEquals(10, result);
    }

    @Test
    public void fitnessFunctionForMultipleSchedule() {
        // Test with multiple job lists
        List<List<Integer>> input = List.of(
                List.of(1, 3),
                List.of(2, 4)
        );
        int result = fitnessFunction.calculateMakespan(input);
        assertEquals(6, result);
    }

    @Test
    public void fitnessFunctionForEmptySchedule() {
        List<List<Integer>> input = List.of();
        int result = fitnessFunction.calculateMakespan(input);
        assertEquals(-1, result);
    }

    @Test
    public void fitnessFunctionForOneOfScheduleIsEmpty() {
        List<List<Integer>> input = List.of(
                List.of(),
                List.of(1, 2, 3, 4)
        );
        int result = fitnessFunction.calculateMakespan(input);
        assertEquals(10, result);
    }
}
