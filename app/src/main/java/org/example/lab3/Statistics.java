package org.example.lab3;

public class Statistics {
  static int total = 0;
  static int rejected = 0;
  static int electric = 0;
  static int gas = 0;
  static int people = 0;
  static int robots = 0;
  static int dining = 0;
  static int notDining = 0;
  static DiningBy diningBy = new DiningBy();
  static Consumption consumption = new Consumption();

  public static class DiningBy {
    static int people = 0;
    static int robots = 0;

    public static int getPeople() {
      return people;
    }

    public static void setPeople(int people) {
      DiningBy.people = people;
    }

    public static void bumpPeople() {
      DiningBy.people += 1;
    }

    public static int getRobots() {
      return robots;
    }

    public static void setRobots(int robots) {
      DiningBy.robots = robots;
    }

    public static void bumpRobots() {
      DiningBy.robots += 1;
    }
  }

  public static class Consumption {
    static int electric = 0;
    static int gas = 0;

    public static int getElectric() {
      return electric;
    }

    public static void setElectric(int electric) {
      Consumption.electric = electric;
    }

    public static void bumpElectricBy(double d) {
      Consumption.electric += d;
    }

    public static int getGas() {
      return gas;
    }

    public static void setGas(int gas) {
      Consumption.gas = gas;
    }

    public static void bumpGasBy(double d) {
      Consumption.gas += d;
    }
  }

  public static int getTotal() {
    return total;
  }

  public static void setTotal(int total) {
    Statistics.total = total;
  }

  public static void bumpTotal() {
    Statistics.total += 1;
  }

  public static int getRejected() {
    return rejected;
  }

  public static void setRejected(int rejected) {
    Statistics.rejected = rejected;
  }

  public static void bumpRejected() {
    Statistics.rejected += 1;
  }

  public static int getElectric() {
    return electric;
  }

  public static void setElectric(int electric) {
    Statistics.electric = electric;
  }

  public static void bumpElectric() {
    Statistics.electric += 1;
  }

  public static int getGas() {
    return gas;
  }

  public static void setGas(int gas) {
    Statistics.gas = gas;
  }

  public static void bumpGas() {
    Statistics.gas += 1;
  }

  public static int getPeople() {
    return people;
  }

  public static void setPeople(int people) {
    Statistics.people = people;
  }

  public static void bumpPeople() {
    Statistics.people += 1;
  }

  public static int getRobots() {
    return robots;
  }

  public static void setRobots(int robots) {
    Statistics.robots = robots;
  }

  public static void bumpRobots() {
    Statistics.robots += 1;
  }

  public static int getDining() {
    return dining;
  }

  public static void setDining(int dining) {
    Statistics.dining = dining;
  }

  public static void bumpDining() {
    Statistics.dining += 1;
  }

  public static int getNotDining() {
    return notDining;
  }

  public static void setNotDining(int notDining) {
    Statistics.notDining = notDining;
  }

  public static void bumpNotDining() {
    Statistics.notDining += 1;
  }

  public static DiningBy getDiningBy() {
    return diningBy;
  }

  public static Consumption getConsumption() {
    return consumption;
  }

}
