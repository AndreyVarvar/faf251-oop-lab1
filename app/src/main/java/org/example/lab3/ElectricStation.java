package org.example.lab3;

import org.example.Lab3;
import org.example.lab3.Car.CarType;
import org.example.misc.Logger;

public class ElectricStation implements Refuelable {
  private static Logger logger = Lab3.factory.create("Electric station");

  @Override
  public boolean accepts(CarType type) {
    return type == CarType.ELECTRIC;
  }

  @Override
  public void refuel(Car car) {
    if (accepts(car.getCarType())) {
      logger.info("Charging car %", car.getId());
      return;
    }

    logger.warn("Can't charge car % because it is of type '%' and not '%'", car.getId(), car.getCarType(),
        CarType.ELECTRIC);
  }

}
