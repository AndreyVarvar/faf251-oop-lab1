package org.example;

import org.example.formatter.Formatter;
import org.example.formatter.PatternFormatter;
import org.example.sink.Sink;
import org.example.sink.ConsoleSink;
import org.example.misc.Logger;

public class Main {
  protected static Formatter formatter = new PatternFormatter();
  protected static Sink sink = new ConsoleSink();
  private static Logger logger = new Logger("main", formatter, sink);

  public static void main(String[] args) throws Exception {
    Lab3.main(args);
  }

  protected static Logger newLogger(String name) {
    return new Logger(name, formatter, sink);
  }
}
