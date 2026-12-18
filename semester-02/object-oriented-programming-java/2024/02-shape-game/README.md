# Shape stack game

A shuffled generator produces squares, triangles, pentagons, circles and bonus circles. The player can keep or discard each shape. Equal areas multiply the score by ten, while matching types remove the top shape.

## Run

From this assignment folder, compile with JDK 21 and run the desired main class.

```sh
javac -encoding UTF-8 -d build src/*.java
java -cp build ShapeGame
```

Enter a positive count per type, a stack capacity and then yes or no for each shape. The game stops when the stack fills or the generator runs out.

## Check the implementation

```sh
javac -encoding UTF-8 -cp build -d build test/Checks.java
java -ea -cp build Checks
```

[Course index](../../README.md)
