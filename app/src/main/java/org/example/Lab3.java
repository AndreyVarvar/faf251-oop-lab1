package org.example;

import org.example.lab3.CarReader;
import org.example.lab3.LinesCarReader;
import org.example.misc.Config;
import org.example.misc.Logger;
import org.example.misc.LoggerFactory;

public class Lab3 extends Main {
  public static Logger logger;
  public static LoggerFactory factory;

  public static void main(String[] args) throws Exception {
    Config config = new Config("src/main/resources/lab3/test-config.txt");
    factory = new LoggerFactory(config);

    logger = factory.create("lab3");

    CarReader reader = new LinesCarReader();
    reader.read("src/main/resources/lab3/cars.txt");

  }
}
