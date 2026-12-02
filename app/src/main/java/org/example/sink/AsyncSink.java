package org.example.sink;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AsyncSink implements Sink, AutoCloseable {
  private Sink sink;
  private ExecutorService executor;

  public AsyncSink(Sink sink) {
    this.sink = sink;
    this.executor = Executors.newSingleThreadExecutor();
  }

  @Override
  public void write(String message) {
    this.executor.submit(() -> this.sink.write(message));
  }

  @Override
  public void close() {
    executor.shutdown();
  }
}
