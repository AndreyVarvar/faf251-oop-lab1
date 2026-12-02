package org.example.lab3;

public class QueueFullException extends RuntimeException {
  public QueueFullException(String message) {
    super(message);
  }
}
