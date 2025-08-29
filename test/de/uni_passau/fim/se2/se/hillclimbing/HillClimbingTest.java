package de.uni_passau.fim.se2.se.hillclimbing;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.Assert.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;


class HillClimbingTest {

    @Mock
    private ScheduleGenerator generator;

    @Mock
    private FitnessFunction fitnessFunction;

    private HillClimbing hillClimbing;


    @BeforeEach
    public void setup(){
        MockitoAnnotations.openMocks(this);
        hillClimbing = new HillClimbing(generator, fitnessFunction);
    }

    @Test
    void runHillClimbingExpectOptimalSolution() {
        int[] jobs = {1, 2, 3, 4};
        int numMachines = 2;
        int maxIterations = 1;
        int restartThreshold = 2;


        List<List<Integer>> initialSchedule = new ArrayList<>();
        initialSchedule.add(Arrays.asList(1, 2));
        initialSchedule.add(Arrays.asList(3, 4));

        List<List<Integer>> neighbourSchedule = new ArrayList<>();
        neighbourSchedule.add(Arrays.asList(1, 4));
        neighbourSchedule.add(Arrays.asList(2, 3));

        when(generator.generateSchedule(jobs, numMachines)).thenReturn(initialSchedule);
        when(generator.getNeighbors(initialSchedule)).thenReturn(Collections.singletonList(neighbourSchedule));
        when(fitnessFunction.calculateMakespan(initialSchedule)).thenReturn(7);
        when(fitnessFunction.calculateMakespan(neighbourSchedule)).thenReturn(5);

        List<List<Integer>> result = hillClimbing.optimize(jobs, numMachines, maxIterations, restartThreshold);

        assertEquals(neighbourSchedule, result);
    }

}
