package org.example.lab3;

import org.example.Lab3;
import org.example.misc.Logger;

public class CarStation {
  private static Logger logger = Lab3.factory.create("Car station");
  private String name;
  private Queue<Car> queue;
  private Refuelable station;
  private Dineable restaurant;

  public CarStation(String name, Queue<Car> queue, Refuelable station, Dineable restaurant) {
    this.name = name;
    this.queue = queue;
    this.station = station;
    this.restaurant = restaurant;
  }

  public boolean canServe(Car car) {
    if (this.station.accepts(car.getCarType()) == false) {
      return false; // wrong fuel type
    }

    if (car.isDining() == false) {
      return true; // can serve fuel, don't need to serve dinner
    }

    if (this.restaurant == null) {
      return false; // passengers expect dinner, can't serve dinner with no restaurant
    }

    return this.restaurant.accepts(car.getPassengers());
  }

  public void addCar(Car car) {
    this.queue.enqueue(car);
  }

  public void serveCars() {
    logger.info("Station '%' served % cars", this.name, this.queue.size());
    for (int i = 0; i < this.queue.size(); i++) {
      Car car = this.queue.dequeue();

      if (car.isDining()) {
        this.restaurant.serveDinner(car);
      }

      this.station.refuel(car);
    }
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public Queue<Car> getQueue() {
    return queue;
  }

  public void setQueue(Queue<Car> queue) {
    this.queue = queue;
  }

  public Refuelable getStation() {
    return station;
  }

  public void setStation(Refuelable station) {
    this.station = station;
  }

  public Dineable getRestaurant() {
    return restaurant;
  }

  public void setRestaurant(Dineable restaurant) {
    this.restaurant = restaurant;
  }
}
