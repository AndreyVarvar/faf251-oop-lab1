package org.example.lab3;

public interface Queue<T> {
  void enqueue(T item);

  T dequeue();

  int size();

  boolean isEmpty();

  default boolean isFull() {
    return false;
  };
}
