# Grid survival game

The player starts with 50 strength on an 11 × 11 board populated by 200 enemies. Items change movement or strength before combat. The objective is to reach the center.

## Run

From this assignment folder, compile with JDK 21 and run the desired main class.

```sh
javac -encoding UTF-8 -d build src/*.java
java -cp build Game
```

Enter u, d, l or r to move, or s to stay in place. Moving across an edge wraps around to the opposite side.

## Check the implementation

```sh
javac -encoding UTF-8 -cp build -d build test/Checks.java
java -ea -cp build Checks
```

[Course index](../../README.md)
