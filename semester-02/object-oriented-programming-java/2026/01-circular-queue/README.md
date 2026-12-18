# Circular integer queue

An array stores integers in FIFO order. Head and tail wrap around the array, keeping insert and remove operations constant-time. Merge appends in place. Concatenate and invert return new queues.

## Run

From this assignment folder, compile with JDK 21 and run the desired main class.

```sh
javac -encoding UTF-8 -d build src/*.java
java -cp build Queue
```

The main method runs 15 examples without user input. An empty removal returns Integer.MIN_VALUE. Equality compares capacity and logical order.

## Check the implementation

```sh
javac -encoding UTF-8 -cp build -d build test/Checks.java
java -ea -cp build Checks
```

[Course index](../../README.md)
