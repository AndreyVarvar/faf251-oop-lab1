package org.example.lab3;

import org.example.Lab3;
import org.example.lab3.Car.Passengers;
import org.example.misc.Logger;

public class RobotDinner implements Dineable {
  private static Logger logger = Lab3.factory.create("Electric station");

  @Override
  public boolean accepts(Passengers passengers) {
    return passengers == Passengers.ROBOTS;
  }

  @Override
  public void serveDinner(Car car) {
    if (accepts(car.getPassengers())) {
      logger.info("Passengers of car % are enjoying a nice *byte* of their meal", car.getId());
      return;
    }

    logger.warn("Food served here is inedible for '%' of car %, the food is only for '%'", car.getPassengers(),
        car.getId(), Passengers.ROBOTS);
  }

}
