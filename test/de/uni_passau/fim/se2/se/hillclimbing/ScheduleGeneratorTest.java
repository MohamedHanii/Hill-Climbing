package de.uni_passau.fim.se2.se.hillclimbing;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


public class ScheduleGeneratorTest {

    private final ScheduleGenerator generator = new ScheduleGenerator();


    int[] emptyJobs = new int[]{};
    int[] jobs = new int[]{1, 2, 3, 4};

    @Test
    public void generateScheduleForEmptyJobsAndNumMachines() {
        List<List<Integer>> solution = generator.generateSchedule(emptyJobs, 0);
        assertTrue(solution.isEmpty());
    }

    @Test
    public void generateScheduleForNonEmptyJobsAndZeroNumMachines() {
        List<List<Integer>> solution = generator.generateSchedule(jobs, 0);
        assertTrue(solution.isEmpty());
    }

    @Test
    public void generateScheduleForNonEmptyJobsAndNonZeroNumMachines() {
        List<List<Integer>> solution = generator.generateSchedule(jobs, 2);
        Assertions.assertFalse(solution.isEmpty());
    }

    @Test
    public void generateScheduleForOneMachine() {
        List<List<Integer>> expected = List.of(Arrays.asList(1, 2, 3, 4));
        List<List<Integer>> solution = generator.generateSchedule(jobs, 1);

        assertEquals(expected, solution);
    }

//    @Test
//    public void generateScheduleForTwoMachines() {
//        List<List<Integer>> expected = List.of(Arrays.asList(1, 2), Arrays.asList(3, 4));
//        List<List<Integer>> solution = generator.generateSchedule(jobs, 2);
//        Assertions.assertEquals(expected, solution);
//    }

    @Test
    void getNeighborsEmptySchedule() {
        List<List<Integer>> schedule = List.of();
        List<List<List<Integer>>> result = generator.getNeighbors(schedule);

        assertTrue(result.isEmpty());
    }

    @Test
    void getNeighborsSingleElementSchedule() {
        List<List<Integer>> schedule = List.of(Arrays.asList(1, 2, 3, 4));
        List<List<List<Integer>>> result = generator.getNeighbors(schedule);

        assertTrue(result.isEmpty());
    }

    @Test
    void getNeighborsMultipleElementsSchedule() {
        List<List<List<Integer>>> expected = List.of(
                List.of(List.of(2), Arrays.asList(3, 4, 1)),
                List.of(List.of(1), Arrays.asList(3, 4, 2)),
                List.of(List.of(1, 2, 3), List.of(4)),
                List.of(List.of(1, 2, 4), List.of(3))
        );
        List<List<Integer>> schedule = List.of(Arrays.asList(1, 2), Arrays.asList(3, 4));

        List<List<List<Integer>>> result = generator.getNeighbors(schedule);

        assertEquals(expected, result);
    }

}
