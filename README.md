# Mars Rover - Thoughtworks Challenge

## Brief Explanation

This is an Object-Oriented Java solution for the Mars Rover challenge from the Thoughtworks Graduate Program Recruitment.

### Design

The project follows clean architecture with a layered design:

- **Domain Layer**: `Plateau.java` and `RoverRobot.java` - Core business objects
- **Controller Layer**: `PlateauController` and `RobotController` - Business logic orchestration
- **Service Layer**: `MarsRoverService` - High-level operations coordinating controllers
- **Factory Layer**: `ServiceFactory` - Singleton pattern for dependency management
- **Main Layer**: `Main.java` - Entry point for file-based input/output

### Architecture

```
src/main/java/com/thoughtworks/MarsRover/
├── Main.java
├── controller/
│   ├── PlateauController.java
│   ├── PlateauControllerImpl.java
│   ├── RobotController.java
│   └── RobotControllerImpl.java
├── domain/
│   ├── Plateau.java
│   └── RoverRobot.java
├── factory/
│   └── ServiceFactory.java
└── service/
    ├── MarsRoverService.java
    └── MarsRoverServiceImpl.java

src/test/java/com/thoughtworks/MarsRover/
├── controller/
│   ├── PlateauControllerTest.java
│   └── RobotControllerTest.java
├── domain/
│   ├── PlateauTest.java
│   └── RoverRobotTest.java
├── factory/
│   └── ServiceFactoryTest.java
└── service/
    └── MarsRoverServiceTest.java
```



## Problem Description

A squad of robotic rovers are to be landed by NASA on a plateau on Mars. Each rover has a position (x, y) and orientation (N, E, S, W). Rovers receive commands to turn left (L), turn right (R), or move forward (M).

## Input/Output Format

### Input
```
5 5
1 2 N
LMLMLMLMM
3 3 E
MMRMMRMRRM
```

### Output
```
1 3 N
5 1 E
```

## Prerequisites

- Java 6 or higher
- Maven 3.0 or higher

## Building the Project

```bash
mvn clean compile
```

## Running Tests

```bash
mvn test
```

## Running the Application

```bash
mvn clean compile exec:java -Dexec.args="input.txt"
```

Or directly with Java:

```bash
java -cp target/classes com.thoughtworks.MarsRover.Main input.txt
```

## Design Decisions

1. **Interfaces for Controllers**: Each controller has an interface to facilitate future extensions
2. **Singleton Factory**: ServiceFactory manages all service instances
3. **Layered Architecture**: Clear separation between domain, controller, service, and main layers
4. **Comprehensive Testing**: All classes tested with JUnit

## Assumptions

1. The plateau's lower-left corner is always at (0, 0)
2. The square directly North from (x, y) is (x, y+1)
3. Rovers cannot move outside the plateau boundaries
4. Input file format is exactly as specified
5. Command strings only contain valid characters (L, R, M)



