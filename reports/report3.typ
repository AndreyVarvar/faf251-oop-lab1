= Laboratory Report - The Car Station
*Student:* Varvariuc Andrei, FAF-251\
*Programming language:* Java

== 1. Interfaces
=== 1.1 List your interfaces and their implementations.
- `Formatter`
  - `AbstractFormatter`
    - `PatternFormatter`
    - `JsonFormatter`
- `Sink`
  - `ConsoleSink`
  - `FileSink`
  - `MultiSink`
  - `AsyncSink`
- `Queue<T>`
  - `CircularQueue<T>`
  - `LinkedQueue<T>`
  - `TerribleQueue<T>`
- `CarReader`
  - `LinesCarReader`
  - `JsonCarReader`
- `Refuelable`
  - `GasStation`
  - `ElectricStation`
- `Dineable`
  - `PeopleDinner`
  - `RobotDinner`

=== 1.2 Pick one call, for example sink.write(line) or queue.dequeue(). Which method runs? When is that decided?
Let's take `sink.write(line)` for example. We have 4 different implementations of the `Sink` interface, all having the same `write` method. Since the interface makes sure that the definition and the visibility of that method is always the same and accessible, we can safely call it. For different implementations the result is different - `ConsoleSink` writes to console, `FileSink` writes to file, `MultiSink` calls other sinks, and `AsyncSink` takes it to a different thread. What happens under the hood is none of our concern, all we need is the guarantee that this structure will work 100% of the time.

=== 1.3 Where are the concrete classes chosen? Is there any other place that knows them?
The concrete classes are defined in the so-called "factories", for example `LoggerFactory` and `StationFactory`. They define concrete classes based on specifications in the config file, but don't tell which ones exactly. The `Logger` class never knows if it has a `ConsoleSink` or a `MultiSink`, only that it implements a `write` method.

== 2. Null Object
=== 2.1 Show the code with null checks, and the code with NoDining.
What changed? Where else could you use the same idea?\

In `LinesCarReader.java`:
```java
  if (car == null) {
    Statistics.bumpRejected();
    logger.info("Car % was rejected", i + 1);
    continue; // no car...
  }
```

NoDining in `CarStation.java`:
```java
  if (this.restaurant == null) {
    return false; // passengers expect dinner, can't serve dinner with no restaurant
  }
```

In regards to changes, there isn't really any. And I'm not really sure what idea is being referenced here.

== 3. Exceptions
=== 3.1 Which exceptions did you write? Where are they thrown, where caught?
Here is a list of exceptions:
- `NoStationException`
  Is thrown when a car couldn't be assigned to any of the car stations - either to not having necessary services, or simply being full. The exception is being caught in the called of the function, where the error is logged and the next car is selected.
- `QueueFullException`
  Is thrown when the `enqueue` method was called on a full queue.
- `ConfigException`
  Is thrown when expected fields in the config file are either missing of filled out incorrectly.
=== 3.2 Empty dequeue: exception or null? Why?
I decided to not return `null` simply because I could not find justification for punishing the developer for not keeping track of the size of the queue. However, with this the developer would punish themselves if they do not make necessary `null` checks.
=== 3.3 Which problems stop the program, and which are only logged? Why?
In the program only a few `ConfigException`s trigger the program shutdown simply because some core part of the program can't initialize properly. All other exception are caught and logged. This is because other exceptions can be handled in a way that does not undermine other parts of the program.

== 4. Results
=== 4.1 A table: seed, --chaos, config, and your stats next to stats.json.

```
py generator.py --seed 1796208551 --chaos 10 --format lines
Wrote 40 cars to cars.txt (10 broken), seed 1796208551
{
    "SEED": 1796208551,
    "TOTAL": 40,
    "REJECTED": 10,
    "ELECTRIC": 10,
    "GAS": 20,
    "PEOPLE": 12,
    "ROBOTS": 18,
    "DINING": 12,
    "NOT_DINING": 18,
    "DINING_BY": {"PEOPLE": 4, "ROBOTS": 8},
    "CONSUMPTION": {"ELECTRIC": 325, "GAS": 610}
}

```

Config:
```
input = ./src/main/resources/lab3/cars.txt
serve.every = 5

log.level = INFO
log.sinks = console, file
log.file = stations.log
log.format = pattern
log.pattern = [%l] %n: %m

station.north = ELECTRIC PEOPLE circular 8
station.south = ELECTRIC ROBOTS linked
station.express = GAS NONE circular 4
station.east = GAS PEOPLE linked
station.west = GAS ROBOTS circular 8

```

My results:
```
{
  "total": 40,
  "rejected": 10,
  "electric": 10,
  "gas": 20,
  "people": 12,
  "robots": 18,
  "dining": 12,
  "notDining": 18,
  "diningBy": {
    "people": 4,
    "robots": 8
  },
  "consumption": {
    "electric": 325,
    "gas": 610
  }
}

```
=== 4.2 stations-broken.conf: why do the numbers not match?
They do match.
```
{
  "total": 40,
  "rejected": 10,
  "electric": 10,
  "gas": 20,
  "people": 12,
  "robots": 18,
  "dining": 12,
  "notDining": 18,
  "diningBy": {
    "people": 4,
    "robots": 8
  },
  "consumption": {
    "electric": 325,
    "gas": 610
  }
}
```

== 5. Reflection
=== 5.1 What was the hardest part? What would you do differently?
The hardest part about this was getting the Gson library to work properly. I had to migrate over to gradle, refactor a lot of my code for it to finally work. On the second place is the config file parser.\ \
In regards to what I would've done differently: I would've immediately made a gradle project instead of waiting until I need it.
