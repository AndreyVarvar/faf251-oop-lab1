package org.example.lab3;

public class CarStation {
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
    return this.station.accepts(car.getCarType()) && (!car.isDining() || this.restaurant.accepts(car.getPassengers()));
  }

  public void addCar(Car car) {
    this.queue.enqueue(car);
  }

  public void serverCars() {
    for (int i = 0; i < this.queue.size(); i++) {
      Car car = this.queue.dequeue();

      if (car.isDining()) {
        this.restaurant.serveDinner(car);
      }

      this.station.refuel(car);
    }
  }
}
