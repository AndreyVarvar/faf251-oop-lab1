package org.example.lab3;

public class CircularQueue<T> implements Queue<T> {
  private int capacity;
  private T[] queue;

  private int head = 0;
  private int tail = 0;
  private int size = 0;

  @SuppressWarnings("unchecked")
  public CircularQueue(int capacity) {
    if (capacity <= 0) {
      throw new IllegalArgumentException("Capacity must be positive");
    }
    this.capacity = capacity;
    this.queue = (T[]) new Object[capacity];
  }

  @Override
  public int size() {
    return this.size;
  }

  @Override
  public T dequeue() {
    if (isEmpty()) {
      return null;
    }

    T item = this.queue[this.head];
    this.queue[this.head] = null;
    this.head = (this.head + 1) % this.capacity;
    this.size -= 1;
    return item;
  }

  @Override
  public boolean isEmpty() {
    return this.size == 0;
  }

  @Override
  public boolean isFull() {
    return this.size == this.capacity;
  }

  @Override
  public void enqueue(T item) {
    if (isFull()) {
      throw new QueueFullException("Queue is full");
    }

    this.queue[this.tail] = item;
    this.tail = (this.tail + 1) % this.capacity;
    this.size += 1;
  }
}
