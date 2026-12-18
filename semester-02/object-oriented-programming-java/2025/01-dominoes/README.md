# Double-six dominoes

A human and a computer build a double-ended chain from a 28-tile stock. The computer chooses the highest-value matching tile. Unplayable draws stay in the hand.

## Run

From this assignment folder, compile with JDK 21 and run the desired main class.

```sh
javac -encoding UTF-8 -d build src/*.java
java -cp build DominoesGame
```

Enter your name, then a displayed zero-based tile index. Enter -1 if no tile matches. Use l or r when both ends match. Enter y to start another round. Blocked rounds with equal totals award neither player points.

## Check the implementation

```sh
javac -encoding UTF-8 -cp build -d build test/Checks.java
java -ea -cp build Checks
```

[Course index](../../README.md)
