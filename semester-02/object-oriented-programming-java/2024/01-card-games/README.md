# Between and Xeri

Two card games share a deck, rank comparisons and a shuffle. Between tests whether the third rank falls strictly between the first two. Xeri deals six cards per player in four rounds and scores captures at the end.

## Run

From this assignment folder, compile with JDK 21 and run the desired main class.

```sh
javac -encoding UTF-8 -d build src/*.java
java -cp build Between
java -cp build Xeri
```

For Between, enter two positive integer balances and a positive bid when prompted. For Xeri, choose a card using the displayed one-based position. A matching pair scores a 10-point sweep, two jacks score 20, and a jack taking a single non-jack does not earn a sweep. Cards left on the table are unscored.

## Check the implementation

```sh
javac -encoding UTF-8 -cp build -d build test/Checks.java
java -ea -cp build Checks
```

[Course index](../../README.md)
