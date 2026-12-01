package src;

import src.misc.Config;
import src.misc.Logger;
import src.misc.LoggerFactory;

public class Lab3 extends Main {
  private static Logger logger;

  public static void main(String[] args) throws Exception {
    Config config = new Config("assets/lab3/test-config.txt");
    LoggerFactory factory = new LoggerFactory(config);

    logger = factory.create("lab3");

    logger.trace("TRACE");
    logger.info("Hello!");
    logger.warn("WARN");
    logger.error("ERROR");
  }
}
