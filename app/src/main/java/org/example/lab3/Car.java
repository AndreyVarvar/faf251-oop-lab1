package org.example.lab3;

import com.google.gson.annotations.SerializedName;

public class Car {
  private int id;
  @SerializedName("type")
  private CarType carType;
  private Passengers passengers;
  private boolean isDining;
  private double consumption;

  public static enum CarType {
    GAS,
    ELECTRIC,
    UNKNOWN;

    public static CarType fromString(String s) {
      if (s.equals("GAS")) {
        return GAS;
      }

      if (s.equals("ELECTRIC")) {
        return ELECTRIC;
      }

      return UNKNOWN;
    }
  }

  public static enum Passengers {
    PEOPLE,
    ROBOTS,
    UNKNOWN;

    public static Passengers fromString(String s) {
      if (s.equals("PEOPLE")) {
        return PEOPLE;
      }

      if (s.equals("ROBOTS")) {
        return ROBOTS;
      }

      return UNKNOWN;
    }
  }

  public Car(int id, CarType carType, Passengers passengers, boolean isDining, double consumption) {
    this.id = id;
    this.carType = carType;
    this.passengers = passengers;
    this.isDining = isDining;
    this.consumption = consumption;
  }

  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public CarType getCarType() {
    return carType;
  }

  public void setCarType(CarType carType) {
    this.carType = carType;
  }

  public Passengers getPassengers() {
    return passengers;
  }

  public void setPassengers(Passengers passengers) {
    this.passengers = passengers;
  }

  public boolean isDining() {
    return isDining;
  }

  public void setDining(boolean isDining) {
    this.isDining = isDining;
  }

  public double getConsumption() {
    return consumption;
  }

  public void setConsumption(double consumption) {
    this.consumption = consumption;
  }

}
