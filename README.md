# Hill Climbing Job Scheduling Algorithm

A Java implementation of the Hill Climbing algorithm with restarts to solve the job scheduling problem. This project demonstrates the application of search-based software engineering techniques to optimize task distribution across multiple machines.

## 🎯 Project Overview

This project implements a hill climbing algorithm to solve the job scheduling problem, where jobs with different processing times need to be distributed across multiple machines to minimize the total completion time (makespan). The algorithm uses hill climbing with restarts to escape local optima and find better solutions.

## 🚀 Features

- **Hill Climbing Algorithm**: Implements the hill climbing optimization technique with restart mechanism
- **Job Scheduling**: Solves the classic job scheduling problem across multiple machines
- **Restart Strategy**: Automatically restarts when stuck in local optima
- **Command Line Interface**: Easy-to-use CLI with configurable parameters
- **Comprehensive Testing**: Full test coverage with JUnit 5 and multiple testing frameworks
- **Code Quality**: Includes code formatting, mutation testing, and code coverage tools

## 🏗️ Architecture

The project consists of four main components:

### Core Classes

- **`Main.java`**: Entry point with CLI interface using Picocli
- **`HillClimbing.java`**: Main algorithm implementation with restart logic
- **`ScheduleGenerator.java`**: Generates random schedules and neighborhood solutions
- **`FitnessFunction.java`**: Calculates makespan (total completion time)

### Algorithm Details

The hill climbing algorithm works as follows:

1. **Initialization**: Generate a random initial schedule
2. **Iteration**: For each iteration:
   - Generate all neighboring solutions by moving one job between machines
   - Select the best neighbor (lowest makespan)
   - If no improvement, decrement restart counter
   - If restart threshold reached, generate new random schedule
3. **Termination**: Return best solution found after maximum iterations

## 📋 Prerequisites

- Java 23 or higher
- Maven 3.6+ (for building and testing)

## 🛠️ Installation & Build

### Clone the Repository
```bash
git clone <repository-url>
cd project
```

### Build the Project
```bash
mvn clean compile
```

### Run Tests
```bash
mvn test
```

### Create Executable JAR
```bash
mvn package
```

## 🚀 Usage

### Command Line Interface

The application provides a command-line interface with the following options:

```bash
java -jar target/HillClimber.jar [OPTIONS]
```

#### Required Options:

- `-i, --max-iterations <number>`: Maximum number of hill climbing iterations
- `-r, --restart-threshold <number>`: Iterations without improvement before restart
- `-j, --jobs <job1,job2,job3,...>`: Comma-separated list of job processing times
- `-m, --num-machines <number>`: Number of machines available

#### Example Usage:

```bash
# Schedule 4 jobs with processing times [2, 3, 4, 5] across 2 machines
# Run for 100 iterations with restart after 10 iterations without improvement
java -jar target/HillClimber.jar -i 100 -r 10 -j 2,3,4,5 -m 2
```

### Programmatic Usage

```java
import de.uni_passau.fim.se2.se.hillclimbing.*;

// Create components
ScheduleGenerator generator = new ScheduleGenerator();
FitnessFunction fitness = new FitnessFunction();
HillClimbing algorithm = new HillClimbing(generator, fitness);

// Define problem
int[] jobs = {2, 3, 4, 5};
int numMachines = 2;
int maxIterations = 100;
int restartThreshold = 10;

// Solve
List<List<Integer>> result = algorithm.optimize(jobs, numMachines, maxIterations, restartThreshold);
int makespan = fitness.calculateMakespan(result);

System.out.println("Optimal schedule: " + result);
System.out.println("Makespan: " + makespan);
```

## 🧪 Testing

The project includes comprehensive testing with multiple frameworks:

- **JUnit 5**: Core testing framework
- **AssertJ**: Fluent assertions
- **Hamcrest**: Matcher library
- **JQwik**: Property-based testing
- **Mockito**: Mocking framework
- **Truth**: Google's assertion library

### Run Tests
```bash
mvn test
```

### Code Coverage
```bash
mvn jacoco:report
```

### Mutation Testing
```bash
mvn pitest:mutationCoverage
```

## 📊 Project Structure

```
project/
├── src/
│   └── de/uni_passau/fim/se2/se/hillclimbing/
│       ├── Main.java              # CLI entry point
│       ├── HillClimbing.java      # Core algorithm
│       ├── ScheduleGenerator.java  # Schedule generation
│       └── FitnessFunction.java   # Fitness calculation
├── test/                          # Test source code
├── pom.xml                        # Maven configuration
└── README.md                      # This file
```

## 🔧 Configuration

### Maven Properties

- **Java Version**: 23
- **Encoding**: UTF-8
- **Main Class**: `de.uni_passau.fim.se2.se.hillclimbing.Main`
- **Final Name**: `HillClimber`

### Build Plugins

- **Compiler Plugin**: Java 23 compilation
- **JAR Plugin**: Executable JAR creation
- **Shade Plugin**: Fat JAR with dependencies
- **Surefire Plugin**: Test execution
- **JaCoCo Plugin**: Code coverage
- **PIT Plugin**: Mutation testing
- **Format Plugin**: Code formatting

## 📈 Performance Considerations

- **Complexity**: O(iterations × machines² × jobs)
- **Memory**: Linear with respect to jobs and machines
- **Restart Strategy**: Helps escape local optima but increases computation time
- **Neighborhood Size**: Grows quadratically with number of machines

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests for new functionality
5. Ensure all tests pass
6. Submit a pull request

## 📝 License

This project is part of the Search-Based Software Engineering course at Universität Passau.

## 👥 Authors

- Universität Passau - FIM SE2 SE Course

## 📚 References

- Hill Climbing Algorithm
- Job Scheduling Problem
- Search-Based Software Engineering
- Optimization Techniques

## 🐛 Known Issues

- The algorithm may get stuck in local optima for certain problem instances
- Performance degrades with large numbers of machines due to neighborhood size
- Random restart strategy may not always find the global optimum

## 🔮 Future Improvements

- Implement simulated annealing for better global optimization
- Add genetic algorithm as alternative optimization method
- Support for job dependencies and constraints
- Parallel processing for large-scale problems
- Visualization of scheduling results 