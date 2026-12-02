package org.example.lab3;

import org.example.lab3.Car.Passengers;

public interface Dineable {
  boolean accepts(Passengers passengers);

  void serveDinner(Car car);
}
