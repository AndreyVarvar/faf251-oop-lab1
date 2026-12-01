package src;

import src.misc.Config;
import src.misc.Logger;

public class Lab3 extends Main {
  private static Logger logger = new Logger("lab1", formatter, sink);

  public static void main(String[] args) {
    Logger.setLogLevel(Logger.Level.TRACE);

    Config config = new Config("assets/lab3/test-config.txt");

  }
}
