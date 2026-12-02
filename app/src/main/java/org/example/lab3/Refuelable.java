package org.example.lab3;

import org.example.lab3.Car.CarType;

public interface Refuelable {
  boolean accepts(CarType type);

  void refuel(Car car);
}
