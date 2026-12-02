package org.example.lab3;

import org.example.Lab3;
import org.example.lab3.Car.CarType;
import org.example.misc.Logger;

public class GasStation implements Refuelable {
  private static Logger logger = Lab3.factory.create("Gas station");

  @Override
  public boolean accepts(CarType type) {
    return type == CarType.GAS;
  }

  @Override
  public void refuel(Car car) {
    if (accepts(car.getCarType())) {
      logger.info("Refueling car %", car.getId());
      return;
    }

    logger.warn("Can't fuel car % because it's '%' and not '%'!", car.getId(), car.getCarType(), CarType.GAS);
  }

}
