package de.uni_passau.fim.se2.se.hillclimbing;

import java.util.ArrayList;
import java.util.List;

/**
 * Hill climbing algorithm with restarts to solve the job scheduling problem.
 */
public final class HillClimbing {

    private final ScheduleGenerator generator;
    private final FitnessFunction fitnessFunction;

    public HillClimbing(ScheduleGenerator generator, FitnessFunction fitnessFunction) {
        this.generator = generator;
        this.fitnessFunction = fitnessFunction;
    }

    /**
     * Optimize the job scheduling problem using the hill climbing algorithm with restarts.
     *
     * @param jobs             the jobs to schedule
     * @param numMachines      the number of machines
     * @param maxIterations    the maximum number of iterations
     * @param restartThreshold the number of iterations without improvement before a restart is
     *                         triggered
     * @return the optimal schedule
     */
    public List<List<Integer>> optimize(
            int[] jobs, int numMachines, int maxIterations, int restartThreshold) {

        List<List<Integer>> currentSolution = generator.generateSchedule(jobs, numMachines);

        List<List<Integer>> best = deepCopyArray(currentSolution);
        int bestFitness = fitnessFunction.calculateMakespan(currentSolution);
        int currentCounter = restartThreshold;
        for (int i = 1; i <= maxIterations; i++) {
            List<List<Integer>> bestNeighbour = null;
            int neighbourFitness = Integer.MAX_VALUE;
            for (List<List<Integer>> neighbour : generator.getNeighbors(currentSolution)) {
                int fitness = fitnessFunction.calculateMakespan(neighbour);
                if (fitness < neighbourFitness) {
                    bestNeighbour = new ArrayList<>(neighbour);
                    neighbourFitness = fitness;
                }
            }

            if (neighbourFitness >= fitnessFunction.calculateMakespan(currentSolution)) {
                currentCounter--;
                if (currentCounter == 0) {
                    currentCounter = restartThreshold;
                    currentSolution = generator.generateSchedule(jobs, numMachines);
                    neighbourFitness = fitnessFunction.calculateMakespan(currentSolution);
                }
            } else {
                currentSolution = bestNeighbour;
            }


            if (neighbourFitness < bestFitness) {
                best = deepCopyArray(currentSolution);
                bestFitness = neighbourFitness;
            }
        }
        return best;
    }

    public List<List<Integer>> deepCopyArray(List<List<Integer>> array) {
        List<List<Integer>> copiedSolution = new ArrayList<>();
        for (List<Integer> innerList : array) {
            copiedSolution.add(new ArrayList<>(innerList));
        }
        return copiedSolution;
    }
}
