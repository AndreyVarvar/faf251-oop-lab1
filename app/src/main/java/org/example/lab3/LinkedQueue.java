package org.example.lab3;

public class LinkedQueue<T> implements Queue<T> {
  private class Node<S> {
    private S data;
    private Node<S> next;

    private Node(S data) {
      this.data = data;
    }
  }

  private Node<T> head;
  private Node<T> tail;
  private int size;

  @Override
  public void enqueue(T item) {
    Node<T> newNode = new Node<T>(item);
    if (isEmpty()) {
      this.head = newNode;
      this.tail = newNode;
    } else {
      this.tail.next = newNode;
      this.tail = newNode;
    }

    this.size += 1;
  }

  @Override
  public T dequeue() {
    if (isEmpty()) {
      return null;
    }

    T item = this.head.data;
    this.head = this.head.next;
    this.size -= 1;

    if (this.head == null) {
      this.tail = null;
    }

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
