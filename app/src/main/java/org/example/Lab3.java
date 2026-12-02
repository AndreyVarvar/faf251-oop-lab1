package org.example;

import org.example.misc.Config;
import org.example.misc.Logger;
import org.example.misc.LoggerFactory;

public class Lab3 extends Main {
  private static Logger logger;

  public static void main(String[] args) throws Exception {
    Config config = new Config("src/main/resources/lab3/test-config.txt");
    LoggerFactory factory = new LoggerFactory(config);

    logger = factory.create("lab3");
  }
}
