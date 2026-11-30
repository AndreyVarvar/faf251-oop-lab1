package src;

import src.formatter.Formatter;
import src.formatter.PatternFormatter;
import src.misc.Logger;
import src.sink.ConsoleSink;
import src.sink.Sink;

public class Main {
  protected static Formatter formatter = new PatternFormatter();
  protected static Sink sink = new ConsoleSink();
  private static Logger logger = new Logger("main", formatter, sink);

  public static void main(String[] args) throws Exception {
  }

  protected static Logger newLogger(String name) {
    return new Logger(name, formatter, sink);
  }
}
