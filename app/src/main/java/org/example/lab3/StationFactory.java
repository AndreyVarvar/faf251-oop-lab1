package org.example.lab3;

import java.util.ArrayList;
import java.util.List;

import org.example.Lab3;
import org.example.misc.Config;
import org.example.misc.Logger;
import org.example.misc.Tokens;

public class StationFactory {
  private Config config;
  private Logger logger = Lab3.factory.create("Station factory");

  public StationFactory(Config config) {
    this.config = config;
  }

  public CarStation create(String name) {
    logger.trace("creating a car station with name '%'", name);

    Tokens tokens = Tokens.tokenize((String) this.config.getOr("station." + name, ""), " ");

    Refuelable station;
    String stationType = tokens.getOr(0, "none");
    switch (stationType) {
      case "GAS":
        station = new GasStation();
        break;

      case "ELECTRIC":
        station = new ElectricStation();
        break;

      default:
        throw new Config.ConfigException("Expected either 'GAS' or 'ELECTRIC' type, but got '" + stationType + "'");
    }

    Dineable restaurant;
    String restaurantType = tokens.getOr(1, "none");
    switch (restaurantType) {
      case "PEOPLE":
        restaurant = new PeopleDinner();
        break;

      case "ROBOTS":
        restaurant = new RobotDinner();
        break;

      case "NONE":
        restaurant = null;
        break;

      default:
        throw new Config.ConfigException(
            "Expected either 'PEOPLE', 'ROBOTS', or 'NONE' type, but got '" + restaurantType + "'");
    }

    Queue<Car> queue;
    String queueType = tokens.getOr(2, "none");
    String capacityString = tokens.getOr(3, "-1");
    Integer capacity;
    try {
      capacity = Integer.parseInt(capacityString);
    } catch (NumberFormatException e) {
      throw new Config.ConfigException("Invalid numeric format: '" + capacityString + "'");
    }

    switch (queueType) {
      case "circular":
        if (capacity == -1) {
          throw new Config.ConfigException("No capacity for " + queueType + " was specified");
        }
        queue = new CircularQueue<>(capacity);
        break;

      case "linked":
        queue = new LinkedQueue<>();
        break;

      case "terrible":
        queue = new TerribleQueue<>();
        break;

      default:
        throw new Config.ConfigException("Unknown queue type: '" + queueType + "'");
    }

    logger.info("A station was build ('%', '%', '%', '%')", name, queueType,
        stationType, restaurantType);
    return new CarStation(name, queue, station, restaurant);
  }

  public List<CarStation> getAll() {
    ArrayList<String> stationNames = new ArrayList<>();
    for (String entry : config.keySet()) {
      Tokens tokens = Tokens.tokenize(entry, "\\.");
      if (tokens.size() > 1 && tokens.get(0).equals("station") && !stationNames.contains(tokens.get(1))) {
        stationNames.add(tokens.get(1));
        logger.trace("Found station with name '%'", tokens.get(1));
      }
    }

    ArrayList<CarStation> stations = new ArrayList<>();
    for (String name : stationNames) {
      try {
        stations.add(this.create(name));
      } catch (Config.ConfigException e) {
        logger.error("Station '%' is broken", name);
      }
    }

    return stations;
  }
}
