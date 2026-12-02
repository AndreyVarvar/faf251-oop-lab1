package org.example.sink;

public interface Sink {
  abstract void write(String message);

  default void close() {
  };
}
