package org.example.lab3;

import org.example.Lab3;
import org.example.lab3.Car.Passengers;
import org.example.misc.Logger;

public class PeopleDinner implements Dineable {
  private static Logger logger = Lab3.factory.create("People dinner");

  @Override
  public boolean accepts(Passengers passengers) {
    return passengers == Passengers.PEOPLE;
  }

  @Override
  public void serveDinner(Car car) {
    if (accepts(car.getPassengers())) {
      logger.info("People of car % are having a nice meal", car.getId());
      return;
    }

    logger.info("Passengers of car % are '%' and can't enjoy meal of '%'", car.getId(), car.getPassengers(),
        Passengers.PEOPLE);
  }

}
