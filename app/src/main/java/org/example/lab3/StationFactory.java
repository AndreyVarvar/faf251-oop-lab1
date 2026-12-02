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
    Refuelable station;
    String stationType = (String) this.config.getOr("station." + name + ".fuel", "none");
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
    String restaurantType = (String) this.config.getOr("station." + name + ".restaurant", "none");
    switch (restaurantType) {
      case "PEOPLE":
        restaurant = new PeopleDinner();
        break;

      case "ROBOTS":
        restaurant = new RobotDinner();
        break;

      default:
        throw new Config.ConfigException("Expected either 'PEOPLE' or 'ROBOTS' type, but got '" + restaurantType + "'");
    }

    Queue<Car> queue;
    String queueType = (String) this.config.getOr("station." + name + ".queue", "none");
    Integer capacity = (Integer) this.config.getOr("station." + name + ".capacity", null);
    switch (queueType) {
      case "circular":
        if (capacity == null) {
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
      stations.add(this.create(name));
    }

    return stations;
  }
}
