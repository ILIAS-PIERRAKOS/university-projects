# Predator–prey simulation

Rabbits and foxes move and breed on a 20 × 20 grid. Each step iterates over a shuffled snapshot so newborns do not move in their birth step.

## Run

From this assignment folder, compile with JDK 21 and run the desired main class.

```sh
javac -encoding UTF-8 -d build src/*.java
java -cp build Simulation
```

Press Enter to start and advance one step at a time. The simulation runs for 1,000 steps. Population counts vary between runs.

## Check the implementation

```sh
javac -encoding UTF-8 -cp build -d build test/Checks.java
java -ea -cp build Checks
```

[Course index](../../README.md)
