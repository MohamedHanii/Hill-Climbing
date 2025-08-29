package de.uni_passau.fim.se2.se.hillclimbing;

import java.util.List;

/**
 * Fitness function for the hill climbing algorithm.
 */
public class FitnessFunction {

    /**
     * Calculates the makespan of a schedule.
     *
     * @param schedule the schedule to calculate the makespan for
     * @return the makespan of the schedule
     */
    int calculateMakespan(List<List<Integer>> schedule) {
        int maxSum = -1;
        for (List<Integer> jobsList : schedule) {
            int sum = 0;
            for (Integer job : jobsList) {
                sum += job;
            }
            maxSum = Math.max(maxSum, sum);
        }
        return maxSum;
    }
}
