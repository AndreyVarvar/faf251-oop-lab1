class Test {
  public static void main(String[] args) {
    DisplayManager m = new DisplayManager("test");

    Display d1 = new Display("TestModel", 1000, 2000, 100);
    Display d2 = new Display("TestModel1", 20000, 1000, 200);

    m.assignDisplay(d1);
    m.assignDisplay(d2);

    System.out.println(d1.getModel() + " " + d1.getSize());
    System.out.println(d2.getModel() + " " + d2.getSize());

    Display bestModel = m.best(1).get(0);
    System.out.println("Best: " + bestModel.getModel() + " " + bestModel.getSize().toString());
  }
}
