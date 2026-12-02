package org.example.lab3;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import org.example.Lab3;
import org.example.lab3.Car.CarType;
import org.example.lab3.Car.Passengers;
import org.example.lab3.Statistics.Consumption;
import org.example.lab3.Statistics.DiningBy;
import org.example.misc.Logger;
import org.example.misc.Tokens;

public class LinesCarReader implements CarReader {
  private static Logger logger = Lab3.factory.create("linesCarReader");

  @Override
  public List<Car> read(String filename) {
    List<Car> cars = List.of();
    Path path = Path.of(filename);

    try (Stream<String> linesStream = Files.lines(path)) {
      ArrayList<String> lines = new ArrayList<>();
      linesStream.forEach(lines::add);

      ArrayList<Car> carsParsing = new ArrayList<>();

      for (int i = 0; i < lines.size(); i++) {
        Statistics.bumpTotal();
        String line = lines.get(i);

        Tokens tokens = Tokens.tokenize(line, " ");

        Car car = carFromTokens(tokens);

        if (car == null) {
          Statistics.bumpRejected();
          logger.info("Car % was rejected", i + 1);
          continue; // no car...
        }

        carsParsing.add(car);
      }

      cars = carsParsing;
    } catch (IOException e) {
      Lab3.logger.error("Error reading file '%'", filename);
    }

    return cars;
  }

  public Car carFromTokens(Tokens tokens) {
    if (tokens.size() != 5) {
      logger.error("Incorrent number of parameters passed. 5 expected, got %", tokens.size());
      return null; // don't crash or throw an error
    }

    String idString = tokens.get(0);
    int id = 0;
    try {
      id = Integer.parseInt(idString);
    } catch (NumberFormatException e) {
      logger.error("ID nust be a number, got '%'", idString);
      return null;
    }

    String carTypeString = tokens.get(1);
    CarType carType = CarType.fromString(carTypeString);
    if (carType == CarType.UNKNOWN) {
      logger.error("Unknown car type: '%'", carTypeString);
      return null;
    }

    String passengersString = tokens.get(2);
    Passengers passengers = Passengers.fromString(passengersString);
    if (passengers == Passengers.UNKNOWN) {
      logger.error("Unknown passenger type: '%'", passengersString);
      return null;
    }

    String isDiningString = tokens.get(3);
    boolean isDining = Boolean.parseBoolean(isDiningString); // will not throw an error when incorrect, instead will
                                                             // evaluate to 'false'

    String consumptionString = tokens.get(4);
    double consumption = 0.0;
    try {
      consumption = Double.parseDouble(consumptionString);
    } catch (NumberFormatException e) {
      logger.error("Consumption nust be a number, got '%'", consumptionString);
      return null;
    }

    if (consumption <= 0.0) {
      logger.error("Consumption must be a number bigger than 0, gor '%'", consumption);
      return null;
    }

    if (carType == CarType.ELECTRIC) {
      Statistics.bumpElectric();
      Consumption.bumpElectricBy(consumption);
    } else if (carType == CarType.GAS) {
      Statistics.bumpGas();
      Consumption.bumpGasBy(consumption);
    }

    if (passengers == Passengers.PEOPLE) {
      Statistics.bumpPeople();
    } else if (passengers == Passengers.ROBOTS) {
      Statistics.bumpRobots();
    }

    if (isDining) {
      Statistics.bumpDining();
      if (passengers == Passengers.ROBOTS) {
        DiningBy.bumpRobots();
      } else if (passengers == Passengers.PEOPLE) {
        DiningBy.bumpPeople();
      }
    } else {
      Statistics.bumpNotDining();
    }

    logger.trace("Car '%' was read", id);
    return new Car(id, carType, passengers, isDining, consumption);
  }
}
