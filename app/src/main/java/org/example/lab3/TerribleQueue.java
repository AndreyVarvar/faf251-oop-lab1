package org.example.lab3;

// FIFO, no more words needed
public class TerribleQueue<T> implements Queue<T> {
  private static int defaultCapacity = 10;

  @SuppressWarnings("unchecked")
  private T[] data = (T[]) new Object[defaultCapacity];
  private int size = 0;

  @Override
  public void enqueue(T item) {
    this.data[this.size] = item;
    this.size += 1;
  }

  @Override
  public T dequeue() {
    if (isEmpty()) {
      return null;
    }

    T item = this.data[this.size - 1];
    this.size -= 1;

    return item;
  }

  @Override
  public int size() {
    return this.size;
  }

  @Override
  public boolean isEmpty() {
    return this.size == 0;
  }

}
