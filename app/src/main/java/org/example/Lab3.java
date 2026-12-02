package org.example;

import java.lang.reflect.Modifier;
import java.util.List;

import org.example.lab3.Car;
import org.example.lab3.CarReader;
import org.example.lab3.Dispatcher;
import org.example.lab3.JsonCarReader;
import org.example.lab3.LinesCarReader;
import org.example.lab3.Statistics;
import org.example.misc.Config;
import org.example.misc.Logger;
import org.example.misc.LoggerFactory;
import org.example.sink.AsyncSink;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class Lab3 extends Main {
  public static Logger logger;
  public static LoggerFactory factory;

  public static void main(String[] args) throws Exception {
    if (args.length == 0) {
      throw new IllegalArgumentException("No config file was specified");
    }
    Config config = new Config(args[0]);
    factory = new LoggerFactory(config);

    logger = factory.create("lab3");

    String input = (String) config.getOr("input", "none.unknown");
    if (input == "none.unknown") {
      throw new Config.ConfigException("No car list file was specified.");
    }

    CarReader reader;
    if (input.endsWith(".txt")) {
      reader = new LinesCarReader();
    } else if (input.endsWith(".json")) {
      reader = new JsonCarReader();
    } else {
      throw new Config.ConfigException("Unknown car list file extension: '" + input + "'");
    }

    List<Car> cars = reader.read(input);

    Dispatcher dispatcher = new Dispatcher(config);

    for (Car car : cars) {
      try {
        dispatcher.dispatch(car);
      } catch (Dispatcher.NoStationException e) {
        logger.error("No free station was found for car '%'", car.getId());
      }
    }
    dispatcher.finish();

    Gson gson = new GsonBuilder()
        .excludeFieldsWithModifiers(Modifier.TRANSIENT)
        .setPrettyPrinting()
        .create();
    String json = gson.toJson(new Statistics());

    logger.info("Final stats: %", json);

    logger.getSink().close();
  }
}
