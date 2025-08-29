package de.uni_passau.fim.se2.se.hillclimbing;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Generates random schedules for the hill climbing algorithm.
 */
public class ScheduleGenerator {

    /**
     * Generates a random schedule for the given jobs and number of machines.
     *
     * @param jobs        the jobs to schedule
     * @param numMachines the number of machines
     * @return a random schedule
     */
    public List<List<Integer>> generateSchedule(int[] jobs, int numMachines) {
        int currentIndex = 0;
        List<List<Integer>> solution = new ArrayList<>();
        int length = jobs.length;

        if (numMachines <= 0 || length == 0) {
            return solution;
        }

        Random random = new Random();
        for (int i = 1; i < numMachines; i++) {
            int randomNumber = random.nextInt((length - currentIndex)) + currentIndex;
            solution.add(generateListFromArray(randomNumber, currentIndex, jobs));
            currentIndex = randomNumber;
        }
        solution.add(generateListFromArray(length, currentIndex, jobs));
        return solution;
    }

    /**
     * Generate all neighbors of the current schedule by moving a single from one machine to another.
     *
     * @param schedule the current schedule
     * @return a list of all neighbors of the current schedule
     */
    public List<List<List<Integer>>> getNeighbors(List<List<Integer>> schedule) {
        List<List<List<Integer>>> neighbours = new ArrayList<>();

        if (schedule.isEmpty() || schedule.size() == 1)
            return neighbours;

        for (int i = 0; i < schedule.size(); i++) {
            for (int j = 0; j < schedule.size(); j++) {
                for (int k = 0; k < schedule.get(i).size(); k++) {
                    if (j != i) {
                        List<List<Integer>> currentNeighbour = new ArrayList<>();
                        for (List<Integer> innerList : schedule) {
                            currentNeighbour.add(new ArrayList<>(innerList));
                        }
                        int currentJob = currentNeighbour.get(i).get(k);
                        currentNeighbour.get(i).remove(k);
                        currentNeighbour.get(j).add(currentJob);
                        neighbours.add(currentNeighbour);
                    }
                }
            }
        }
        return neighbours;
    }

    public List<Integer> generateListFromArray(int endIndex, int currentIndex, int[] jobs) {
        List<Integer> currentJobs = new ArrayList<>();
        for (int j = currentIndex; j < endIndex; j++) {
            currentJobs.add(jobs[j]);
        }
        return currentJobs;
    }
}
