package org.example.lab3;

import java.util.List;

import org.example.Lab3;
import org.example.misc.Config;
import org.example.misc.Logger;

public class Dispatcher {
  private static Logger logger = Lab3.factory.create("Dispatcher");
  private List<CarStation> stations;
  private int serveEvery;
  private int enqueued = 0;

  public Dispatcher(Config config) {
    StationFactory stationFactory = new StationFactory(config);
    this.stations = stationFactory.getAll();

    String serveEveryString = (String) config.getOr("serve.every", "-1");
    try {
      this.serveEvery = Integer.parseInt(serveEveryString);
    } catch (NumberFormatException e) {
      throw new Config.ConfigException(
          "Invalid numeric format for 'serve.every': '" + serveEveryString + "', must be an integer");
    }

    if (serveEvery < 1) {
      throw new Config.ConfigException("serve.every must be a number greater than 0");
    }
  }

  public void dispatch(Car car) {
    boolean enqueued = false;
    for (CarStation station : this.stations) {
      if (station.canServe(car)) {
        if (station.getQueue().isFull()) {
          logger.warn("The '%' car station is full and cannot serve car '%'", station.getName(), car.getId());
          continue;
        }

        logger.trace("Car '%' was added to the queue of the station '%'", car.getId(), station.getName());
        station.getQueue().enqueue(car);
        enqueued = true;
        this.enqueued += 1;
        break;
      }
    }

    if (!enqueued) {
      throw new NoStationException();
    }

    if (this.enqueued == this.serveEvery) {
      this.enqueued = 0;
      for (CarStation station : this.stations) {
        station.serveCars();
      }
    }
  }

  public void finish() {
    for (CarStation station : this.stations) {
      station.serveCars();
    }
  }

  public class NoStationException extends RuntimeException {
  }
}
