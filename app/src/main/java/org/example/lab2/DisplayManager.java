package org.example.lab2;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.example.misc.Logger;

public class DisplayManager {
  private String name;
  private List<Display> assignedDisplays;
  private Logger logger;

  public DisplayManager(String name, Logger logger) {
    this.name = name;
    this.assignedDisplays = new ArrayList<Display>() {
    };
    this.logger = logger;

    this.logger.trace("Created manager: '%'", name);
  }

  public DisplayManager(String name) {
    this(name, new Logger(name));
  }

  public void assignDisplay(Display d) {
    this.assignedDisplays.add(d);
    this.logger.trace("A display was assigned to '%': '%'", this.name, d.getModel());
  }

  public void assist() {
    if (this.assignedDisplays.size() == 0) {
      logger.warn("'%' manager has no displays assigned and cannot assist!", name);
      return;
    }

    System.out.println("Hello, I'm " + this.name + " and here are the displays: ");
    for (int i = 1; i < this.assignedDisplays.size(); i++) {
      this.assignedDisplays.get(i - 1).compareWithMonitor(this.assignedDisplays.get(i));
    }
  }

  // assist in having best two displays
  public List<Display> best(int topN) {
    this.assignedDisplays.sort(Comparator.comparingDouble(display -> display.getSize()));

    ArrayList<Display> topNDisplays = new ArrayList<>();
    for (int i = this.assignedDisplays.size() - 1; i >= this.assignedDisplays.size() - 1 - topN; i--) {
      topNDisplays.add(this.assignedDisplays.get(i));
    }

    return topNDisplays;
  }

  public String getName() {
    return this.name;
  }

  public Display buyDisplay(Display d) {
    if (!this.assignedDisplays.contains(d)) {
      this.logger.warn("A display was removed that was not in the assigned display list: '%'", d.getModel());
    }

    this.assignedDisplays.remove(d);
    this.logger.info("A display was bought: '%'", d.getModel());
    return d;
  }

  public Display buyDisplay(String model) {
    for (Display display : this.assignedDisplays) {
      if (display.getModel().equals(model)) {
        this.assignedDisplays.remove(display);
        this.logger.info("A display was bought: '%'", model);
        return display;
      }
    }

    this.logger.warn("'%' model cannot be bought as it is not in the assigned display list", model);
    return null;
  }
}
