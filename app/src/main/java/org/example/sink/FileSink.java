package org.example.sink;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class FileSink implements Sink {
  private Path path;

  public FileSink(String filename) {
    this.path = Path.of(filename);
  }

  public void write(String message) {
    try {
      Files.writeString(
          this.path,
          message,
          StandardOpenOption.CREATE,
          StandardOpenOption.APPEND);
    } catch (IOException e) {
      System.out.println("An error was caught when trying to write to the following file: " + path.toString());
      e.printStackTrace();
      System.exit(1);
    }
  }
}
