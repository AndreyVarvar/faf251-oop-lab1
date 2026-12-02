package org.example.sink;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.function.Predicate;

public class MultiSink implements Sink {
  private ArrayList<Sink> sinks = new ArrayList<>();

  public MultiSink(Sink... sinks) {
    this.sinks = new ArrayList<>(Arrays.asList(sinks));
  }

  public MultiSink() { // we already have an empty list...
  }

  public void addSink(Sink sink) {
    this.sinks.add(sink);
  }

  public Sink popSink(Predicate<Sink> condition) {
    for (Sink sink : this.sinks) {
      if (condition.test(sink)) {
        this.sinks.remove(sink);
        return sink;
      }
    }

    return null; // no such sink was found
  }

  public void write(String message) {
    this.sinks.forEach(sink -> sink.write(message));
  }
}
